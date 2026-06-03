package controllers;

import dao.OrganizationDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.Organization;
public class OrganizationController {

    @FXML private TableView<Organization> orgTable;
    @FXML private TableColumn<Organization, Integer> idCol;
    @FXML private TableColumn<Organization, String> nameCol;
    @FXML private TableColumn<Organization, String> typeCol;
    @FXML private TableColumn<Organization, String> contactCol;

    @FXML private TextField nameField;
    @FXML private TextField typeField;
    @FXML private TextField contactField;

    private final OrganizationDAO dao = new OrganizationDAO();
@FXML
    public void initialize() {
        loadData();

        idCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        nameCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        typeCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getType()));

        contactCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getContactInfo()));
    }
private void loadData() {
        orgTable.getItems().setAll(dao.getAllOrganizations());
    }

    @FXML
    private void addOrg() {

        if (nameField.getText().isEmpty()
                || typeField.getText().isEmpty()
                || contactField.getText().isEmpty()) {

            showAlert("Please fill all fields", Alert.AlertType.WARNING);
            return;
        }

        Organization o = new Organization();
        o.setName(nameField.getText());
        o.setType(typeField.getText());

    o.setContactInfo(contactField.getText());

        boolean success = dao.addOrganization(o);

        if (success) {
            showAlert("Organization added successfully", Alert.AlertType.INFORMATION);
            clear();
            loadData();
        } else {
            showAlert("Failed to add organization", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void updateOrg() {

        Organization selected = orgTable.getSelectionModel().getSelectedItem();
    
     if (selected == null) {
            showAlert("Select organization first", Alert.AlertType.WARNING);
            return;
        }

        selected.setName(nameField.getText());
        selected.setType(nameField.getText());
        selected.setContactInfo(contactField.getText());

        dao.updateOrganization(selected);

        loadData();
        clear();

        showAlert("Organization updated", Alert.AlertType.INFORMATION);
    }

     @FXML
    private void deleteOrg() {

        Organization selected = orgTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select organization first", Alert.AlertType.WARNING);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setContentText("Delete this organization?");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            dao.deleteOrganization(selected.getId());
            loadData();
            showAlert("Deleted successfully", Alert.AlertType.INFORMATION);
        }
    
    }

    @FXML
    private void resetForm() {
        clear();
    }

    private void clear() {
        nameField.clear();
        typeField.clear();
        contactField.clear();
    }

    private void showAlert(String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("GHADS");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    }
