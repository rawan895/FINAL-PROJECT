package controllers;

import dao.AidDAO;
import dao.FamilyDAO;
import config.CurrentSession;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import models.User;
import java.time.LocalDate;

public class AidDistributionController {

     @FXML
    private TextField familyIdField;

    @FXML
    private TextField orgIdField;

    @FXML
    private TextField aidTypeField;

    private final AidDAO dao = new AidDAO();
    private final FamilyDAO familyDAO = new FamilyDAO();

    @FXML
    private void addAid() {

        // 1. Validation
        if (familyIdField.getText().isEmpty()
                || orgIdField.getText().isEmpty()
                || aidTypeField.getText().isEmpty()) {

            show("Please fill all fields", Alert.AlertType.WARNING);
            return;
        }

        int familyId;
        int orgId;
     try {
            familyId = Integer.parseInt(familyIdField.getText());
            orgId = Integer.parseInt(orgIdField.getText());
        } catch (Exception e) {
            show("IDs must be numbers", Alert.AlertType.ERROR);
            return;
        }

        String type = aidTypeField.getText();

        // 2. Get vulnerability level
        String level = familyDAO.getVulnerabilityLevel(familyId);

        // 3. Get logged coordinator
        User user = CurrentSession.getUser();
        int coordinatorId = user.getId();
    // 4. Save aid
        boolean success = dao.addAid(
                familyId,
                orgId,
                coordinatorId,
                type,
                LocalDate.now(),
                level
        );

        // 5. Result
        if (success) {
            show("Aid recorded successfully", Alert.AlertType.INFORMATION);
            clear();
        } else {
            show("Rejected (Duplicate Rule or invalid case)", Alert.AlertType.ERROR);
        }
    }
    
    private void clear() {
        familyIdField.clear();
        orgIdField.clear();
        aidTypeField.clear();
    }

    private void show(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("GHADS");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    
    
    
}
