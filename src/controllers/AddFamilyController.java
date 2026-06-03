package controllers;

import dao.FamilyDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.Family;

public class AddFamilyController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField nationalIdField;

    @FXML
    private ComboBox<String> vulnerabilityCombo;

    private final FamilyDAO familyDAO = new FamilyDAO();

    @FXML
    public void initialize() {
        vulnerabilityCombo.getItems().addAll("HIGH", "MEDIUM", "LOW");
    }

    @FXML
    private void saveFamily() {

        // 1. Validation (empty fields)
        if (nameField.getText().isEmpty()
                || nationalIdField.getText().isEmpty()
                || vulnerabilityCombo.getValue() == null) {

            showAlert("Please fill all fields", Alert.AlertType.WARNING);
            return;
        }
        // 2. National ID validation (9 digits)
        if (!nationalIdField.getText().matches("\\d{9}")) {
            showAlert("National ID must be 9 digits only", Alert.AlertType.ERROR);
            return;
        }

        // 3. Duplicate check
        if (familyDAO.isFamilyExists(nationalIdField.getText())) {
            showAlert("Family already exists (National ID duplicate)", Alert.AlertType.ERROR);
            return;
        }
        // 4. Create Family object
        Family f = new Family();
        f.setName(nameField.getText());
        f.setNationalId(nationalIdField.getText());
        f.setVulnerabilityLevel(vulnerabilityCombo.getValue());

        // 5. Save to DB
        boolean success = familyDAO.addFamily(f);

        if (success) {
            showAlert("Family added successfully", Alert.AlertType.INFORMATION);

            clear();

            // OPTIONAL: refresh table if you have it
            // loadFamilies();
        } else {
            showAlert("Failed to add family", Alert.AlertType.ERROR);
        }
    }

    // RESET BUTTON
    @FXML
    private void resetForm() {
        clear();
    }

    private void clear() {
        nameField.clear();
        nationalIdField.clear();
        vulnerabilityCombo.setValue(null);
    }

    private void showAlert(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("GHADS");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
