package controllers;

import config.CurrentSession;
import dao.UserDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import models.User;

public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    private final UserDAO userDAO = new UserDAO();

    @FXML
    public void login() {

        if (usernameField.getText().isEmpty()
                || passwordField.getText().isEmpty()) {

            show("Please fill all fields", Alert.AlertType.WARNING);
            return;
        }

        User user = userDAO.login(
                usernameField.getText(),
                passwordField.getText()
        );

        if (user == null) {
            show("Wrong username or password", Alert.AlertType.ERROR);
            return;
        }

        // SAVE SESSION (IMPORTANT)
        CurrentSession.setUser(user);

        try {
            String view = user.getRole().equalsIgnoreCase("ADMIN")
                    ? "/views/AdminDashboard.fxml"
                    : "/views/CoordinatorDashboard.fxml";
            Parent root = FXMLLoader.load(getClass().getResource(view));
            Stage stage = (Stage) usernameField.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("GHADS System");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void show(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setContentText(msg);

        alert.showAndWait();
    }

}
