package com.hospital.ui.controller;

import com.hospital.model.Patient;
import com.hospital.service.HospitalService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HospitalController {
    @FXML private TextField nameField;
    @FXML private TextField idField;
    @FXML private CheckBox emergencyCheck;
    @FXML private TextField searchField;
    @FXML private Label searchStatus;
    @FXML private ListView<Patient> emergencyListView;
    @FXML private ListView<Patient> normalListView;

    private HospitalService hospitalService;
    private ObservableList<Patient> emergencyList;
    private ObservableList<Patient> normalList;

    @FXML
    public void initialize() {
        hospitalService = new HospitalService(100);
        emergencyList = FXCollections.observableArrayList();
        normalList = FXCollections.observableArrayList();
        
        emergencyListView.setItems(emergencyList);
        normalListView.setItems(normalList);
    }

    @FXML
    private void handleRegistration() {
        String name = nameField.getText();
        String idStr = idField.getText();
        boolean isEmergency = emergencyCheck.isSelected();

        if (name.isEmpty() || idStr.isEmpty()) return;

        try {
            int id = Integer.parseInt(idStr);
            hospitalService.registerPatient(id, name, isEmergency);
            
            Patient p = hospitalService.searchPatient(id);
            if (isEmergency) {
                emergencyList.add(0, p);
            } else {
                normalList.add(p);
            }
            
            clearInput();
        } catch (NumberFormatException e) {
            // handle error
        }
    }

    @FXML
    private void handleSearch() {
        String idStr = searchField.getText();
        if (idStr.isEmpty()) return;

        try {
            int id = Integer.parseInt(idStr);
            Patient p = hospitalService.searchPatient(id);
            if (p != null) {
                searchStatus.setText("Found: " + p.getName());
                searchStatus.setStyle("-fx-text-fill: #10b981;");
            } else {
                searchStatus.setText("Not found.");
                searchStatus.setStyle("-fx-text-fill: #ef4444;");
            }
        } catch (NumberFormatException e) {
            searchStatus.setText("Invalid ID.");
        }
    }

    @FXML
    private void handleProcessEmergency() {
        if (!emergencyList.isEmpty()) {
            hospitalService.processEmergency();
            emergencyList.remove(0);
        }
    }

    @FXML
    private void handleProcessNormal() {
        if (!normalList.isEmpty()) {
            hospitalService.processNormal();
            normalList.remove(0);
        }
    }

    private void clearInput() {
        nameField.clear();
        idField.clear();
        emergencyCheck.setSelected(false);
    }
}
