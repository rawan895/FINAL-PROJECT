package controllers;

import dao.UserDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.User;

public class AddUserController {

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField emailField;

    @FXML
    private ComboBox<String> roleCombo;

    @FXML
    private TextField orgIdField;

    private final UserDAO userDAO = new UserDAO();

    @FXML
    public void initialize() {
        roleCombo.getItems().addAll("ADMIN", "COORDINATOR");
    }

    @FXML
    private void saveUser() {

        // 1. Empty validation
        if (fullNameField.getText().isEmpty()
                || usernameField.getText().isEmpty()
                || passwordField.getText().isEmpty()
                || emailField.getText().isEmpty()
                || roleCombo.getValue() == null
                || orgIdField.getText().isEmpty()) {

            showAlert("Please fill all fields", Alert.AlertType.WARNING);
            return;
        }

        // 2. Password validation
        if (passwordField.getText().length() < 8) {
            showAlert("Password must be at least 8 characters", Alert.AlertType.ERROR);
            return;
        }

        // 3. Email format validation
        if (!emailField.getText().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            showAlert("Invalid email format", Alert.AlertType.ERROR);
            return;
        }

        // 4. Organization ID validation
        int orgId;
        try {
            orgId = Integer.parseInt(orgIdField.getText());
        } catch (Exception e) {
            showAlert("Organization ID must be a number", Alert.AlertType.ERROR);
            return;
        }

        // 5. UNIQUE CHECK (important for grade)
        if (userDAO.isUsernameExists(usernameField.getText())) {
            showAlert("Username already exists", Alert.AlertType.ERROR);
            return;
        }
        if (userDAO.isEmailExists(emailField.getText())) {
            showAlert("Email already exists", Alert.AlertType.ERROR);
            return;
        }

        // 6. Create user object
        User user = new User();
        user.setFullName(fullNameField.getText());
        user.setUsername(usernameField.getText());
        user.setPassword(passwordField.getText());
        user.setEmail(emailField.getText());
        user.setRole(roleCombo.getValue());
        user.setOrganizationId(orgId);
        user.setPhoto(null); // bonus feature later

        // 7. Save
        boolean success = userDAO.addUser(user);

        if (success) {
            showAlert("User Added Successfully!", Alert.AlertType.INFORMATION);
            clearFields();

            // optional refresh
            // loadUsers();
        } else {
            showAlert("Failed to add user", Alert.AlertType.ERROR);
        }
    }

    // RESET BUTTON (required)
    @FXML
    private void resetForm() {
        clearFields();
    }

    private void clearFields() {
        fullNameField.clear();
        usernameField.clear();
        passwordField.clear();
        emailField.clear();
        roleCombo.setValue(null);
        orgIdField.clear();
        fullNameField.requestFocus();
    }

    private void showAlert(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("GHADS System");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

}
