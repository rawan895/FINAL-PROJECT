package controllers;

import dao.FamilyDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.Family;

public class FamilyController {

    @FXML
    private TableView<Family> familyTable;
    @FXML
    private TableColumn<Family, Integer> idCol;
    @FXML
    private TableColumn<Family, String> nameCol;
    @FXML
    private TableColumn<Family, String> nationalIdCol;
    @FXML
    private TableColumn<Family, String> levelCol;

    @FXML
    private TextField nameField;
    @FXML
    private TextField nationalIdField;
    @FXML
    private ComboBox<String> levelCombo;

    private final FamilyDAO dao = new FamilyDAO();

    @FXML
    public void initialize() {

        levelCombo.getItems().addAll("HIGH", "MEDIUM", "LOW");

        loadData();

        idCol.setCellValueFactory(d
                -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getId()).asObject());

        nameCol.setCellValueFactory(d
                -> new javafx.beans.property.SimpleStringProperty(d.getValue().getName()));

        nationalIdCol.setCellValueFactory(d
                -> new javafx.beans.property.SimpleStringProperty(d.getValue().getNationalId()));

        levelCol.setCellValueFactory(d
                -> new javafx.beans.property.SimpleStringProperty(d.getValue().getVulnerabilityLevel()));
    }

    private void loadData() {
        familyTable.getItems().setAll(dao.getAllFamilies());
    }

    @FXML
    private void addFamily() {

        if (nameField.getText().isEmpty()
                || nationalIdField.getText().isEmpty()
                || levelCombo.getValue() == null) {

            showAlert("Please fill all fields", Alert.AlertType.WARNING);
            return;
        }

        if (!nationalIdField.getText().matches("\\d{9}")) {
            showAlert("National ID must be 9 digits", Alert.AlertType.ERROR);
            return;
        }

        if (dao.isFamilyExists(nationalIdField.getText())) {
            showAlert("Family already exists!", Alert.AlertType.ERROR);

            return;
        }

        Family f = new Family();
        f.setName(nameField.getText());
        f.setNationalId(nationalIdField.getText());
        f.setVulnerabilityLevel(levelCombo.getValue());

        dao.addFamily(f);

        loadData();
        clear();

        showAlert("Family added successfully", Alert.AlertType.INFORMATION);
    }

    @FXML
    private void updateFamily() {

        Family selected = familyTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select a family first", Alert.AlertType.WARNING);
            return;
        }

        selected.setName(nameField.getText());
        selected.setNationalId(nationalIdField.getText());
        selected.setVulnerabilityLevel(levelCombo.getValue());

        dao.updateFamily(selected);

        loadData();
        clear();
        showAlert("Family updated successfully", Alert.AlertType.INFORMATION);
    }

    @FXML
    private void deleteFamily() {

        Family selected = familyTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select a family first", Alert.AlertType.WARNING);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setContentText("Delete this family?");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            dao.deleteFamily(selected.getId());
            loadData();

            showAlert("Family deleted", Alert.AlertType.INFORMATION);
        }
    }

    private void clear() {
        nameField.clear();
        nationalIdField.clear();
        levelCombo.setValue(null);
    }

    private void showAlert(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setContentText(msg);
        alert.showAndWait();
    }

   
}
