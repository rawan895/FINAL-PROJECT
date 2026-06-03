package controllers;

import dao.UserDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.User;

public class ProfileController {

    @FXML
    private TextField fullNameField;
    @FXML
    private TextField usernameField;
    @FXML
    private TextField emailField;

    private User currentUser;
    private final UserDAO dao = new UserDAO();

    public void setUser(User user) {
        this.currentUser = user;

        if (user != null) {
            fullNameField.setText(user.getFullName());
            usernameField.setText(user.getUsername());
            emailField.setText(user.getEmail());
        }
    }

    @FXML
    private void updateProfile() {

        if (currentUser == null) {
            show("No user loaded", Alert.AlertType.ERROR);
            return;
        }

        if (fullNameField.getText().isEmpty()
                || usernameField.getText().isEmpty()
                || emailField.getText().isEmpty()) {

            show("Please fill all fields", Alert.AlertType.WARNING);
            return;
        }
        currentUser.setFullName(fullNameField.getText());
        currentUser.setUsername(usernameField.getText());
        currentUser.setEmail(emailField.getText());

        boolean success = dao.updateUser(currentUser);

        show(
                success ? "Profile updated successfully" : "Update failed",
                success ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR
        );
    }

    @FXML
    private void resetFields() {
        if (currentUser != null) {

            fullNameField.setText(currentUser.getFullName());
            usernameField.setText(currentUser.getUsername());
            emailField.setText(currentUser.getEmail());
        }
    }

    private void show(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("GHADS");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

}
