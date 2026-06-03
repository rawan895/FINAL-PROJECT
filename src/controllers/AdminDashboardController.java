package controllers;

import dao.UserDAO;
import dao.DashboardDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import models.User;

public class AdminDashboardController {

    @FXML
    private TableView<User> usersTable;

    @FXML
    private TableColumn<User, Integer> idCol;

    @FXML
    private TableColumn<User, String> nameCol;

    @FXML
    private TableColumn<User, String> usernameCol;

    @FXML
    private TableColumn<User, String> emailCol;

    @FXML
    private TableColumn<User, String> roleCol;

    @FXML
    private Label usersCount;

    @FXML
    private Label orgCount;

    @FXML
    private Label familiesCount;

    @FXML
    private Label servedCount;

    @FXML
    private Label notServedCount;

    private final UserDAO userDAO = new UserDAO();
    private final DashboardDAO dao = new DashboardDAO();

    @FXML
    public void initialize() {
        setupColumns();
        loadUsers();
        loadStats();
    }

    private void setupColumns() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        roleCol.setCellValueFactory(new PropertyValueFactory<>("role"));
    }

    @FXML
    public void loadUsers() {
        usersTable.getItems().setAll(userDAO.getAllUsers());
    }

    @FXML
    private void deleteUser() {

        User selected = usersTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a user first", Alert.AlertType.WARNING);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setContentText("Are you sure you want to delete this user?");

        if (confirm.showAndWait().get() == ButtonType.OK) {

            userDAO.deleteUser(selected.getId());
            loadUsers();
            showAlert("User deleted successfully", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    private void addUser() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/AddUser.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Add User");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadStats() {
        usersCount.setText(String.valueOf(dao.countUsers()));
        orgCount.setText(String.valueOf(dao.countOrganizations()));
        familiesCount.setText(String.valueOf(dao.countFamilies()));
        servedCount.setText(String.valueOf(dao.countServedFamilies()));
        notServedCount.setText(String.valueOf(dao.countNotServedFamilies()));
    }

    @FXML
    private void exitApp() {
        System.exit(0);
    }

    @FXML
    private void aboutApp() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About GHADS");
        alert.setHeaderText(null);
        alert.setContentText(
                "GHADS System for humanitarian aid coordination.\nDeveloper: Rawan Ayman"
        );
        alert.showAndWait();
    }

    private void showAlert(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("GHADS");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    private boolean darkMode = false;

    @FXML
    private void setFontSmall() {
        usersCount.getScene().getRoot().setStyle("-fx-font-size: 10px;");
    }

    @FXML
    private void setFontMedium() {
        usersCount.getScene().getRoot().setStyle("-fx-font-size: 14px;");
    }

    @FXML
    private void setFontLarge() {
        usersCount.getScene().getRoot().setStyle("-fx-font-size: 18px;");
    }

    @FXML
    private void setFontArial() {
        usersCount.getScene().getRoot().setStyle("-fx-font-family: Arial;");
    }

    @FXML
    private void setFontVerdana() {
        usersCount.getScene().getRoot().setStyle("-fx-font-family: Verdana;");
    }

    @FXML
    private void toggleDarkMode() {

        if (!darkMode) {
            usersCount.getScene().getRoot().setStyle(
                    "-fx-background-color: #2b2b2b; -fx-text-fill: white;"
            );
        } else {
            usersCount.getScene().getRoot().setStyle("");
        }

        darkMode = !darkMode;
    }
}
