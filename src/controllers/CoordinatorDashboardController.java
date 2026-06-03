package controllers;

import config.CurrentSession;
import dao.FamilyDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class CoordinatorDashboardController {

    @FXML
    private Label totalFamiliesLabel;
    @FXML
    private Label servedFamiliesLabel;
    @FXML
    private Label notServedFamiliesLabel;

    private final FamilyDAO familyDAO = new FamilyDAO();

    @FXML
    public void initialize() {
        loadStats();
    }

    private void loadStats() {
        int total = familyDAO.getAllFamilies().size();
        int served = familyDAO.getServedFamiliesCount();
        int notServed = total - served;

        totalFamiliesLabel.setText(String.valueOf(total));
        servedFamiliesLabel.setText(String.valueOf(served));
        notServedFamiliesLabel.setText(String.valueOf(notServed));
    }

    @FXML
    private void openFamilies() {
        openWindow("/views/AddFamily.fxml", "Families");
    }

    @FXML
    private void openAid() {
        openWindow("/views/AidDistribution.fxml", "Aid Distribution");
    }

    @FXML
    private void openProfile() {
        try {
            FXMLLoader loader
                    = new FXMLLoader(getClass().getResource("/views/Profile.fxml"));

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("My Profile");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void logout() {
        CurrentSession.clearSession();

        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/Login.fxml"));
            Stage stage = (Stage) totalFamiliesLabel.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void openWindow(String path, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
