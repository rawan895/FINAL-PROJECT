package controllers;

import dao.UserDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import models.User;

public class ChangePasswordController {

    @FXML
    private PasswordField oldPass;

    @FXML
    private PasswordField newPass;

    private final UserDAO dao = new UserDAO();
    private User currentUser;

    public void setUser(User user) {
        this.currentUser = user;
    }

    @FXML
    private void changePassword() {

        // 1. Check null user
        if (currentUser == null) {
            show("No user logged in", Alert.AlertType.ERROR);
            return;
        }

        // 2. Empty validation
        if (oldPass.getText().isEmpty()
                || newPass.getText().isEmpty()) {

            show("Please fill all fields", Alert.AlertType.WARNING);
            return;
        }

        // 3. Password length validation
        if (newPass.getText().length() < 8) {
            show("Password must be at least 8 characters", Alert.AlertType.ERROR);
            return;
        }

        // 4. Change password
        boolean ok = dao.changePassword(
                currentUser.getId(),
                oldPass.getText(),
                newPass.getText()
        );

        if (ok) {
            show("Password changed successfully", Alert.AlertType.INFORMATION);
            oldPass.clear();
            newPass.clear();
        } else {
            show("Wrong old password", Alert.AlertType.ERROR);
        }
    }

    private void show(String msg, Alert.AlertType type) {
        Alert a = new Alert(type);
        a.setTitle("GHADS");
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

}
