/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.ambulance_dispatch.controller;

import com.example.ambulance_dispatch.model.CallRecord;
import com.example.ambulance_dispatch.service.CallRecordService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
/**
 *
 * @author akuecyel
 */

@Component
@RequiredArgsConstructor
public class DispatcherController {
    private final CallRecordService callRecordService;
   

    @FXML private TableView<CallRecord> callTable;
    @FXML private TableColumn<CallRecord, String> colName;
    @FXML private TableColumn<CallRecord, String> colPhone;
    @FXML private TableColumn<CallRecord, String> colLocation;
    @FXML private TableColumn<CallRecord, String> colType;
    @FXML private TableColumn<CallRecord, CallRecord.Status> colStatus;
    @FXML private TableColumn<CallRecord, String> colLastUpdate;

    @FXML private TextField callerName;
    @FXML private TextField callerPhone;
    @FXML private TextField incidentLocation;
    @FXML private ComboBox<String> incidentType;
    @FXML private TextArea callNotes;

    @FXML private TextArea updateNotes;
    @FXML private ComboBox<CallRecord.Status> updateStatus;

    private ObservableList<CallRecord> callList;

   
    @FXML
    public void initialize() {
        // Set up table columns
        colName.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCallerName()));
        colPhone.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCallerPhone()));
        colLocation.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getIncidentLocation()));
        colType.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getIncidentType()));
        colStatus.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getStatus()));
        colLastUpdate.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().getLastUpdate() != null ? data.getValue().getLastUpdate().toString() : ""
        ));

        // Dropdowns
        incidentType.setItems(FXCollections.observableArrayList("Medical Emergency", "Accident", "Fire", "Other"));
        updateStatus.setItems(FXCollections.observableArrayList(CallRecord.Status.values()));

        // Load data
        refreshTable();

        // Select row event
        callTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                updateNotes.setText(newSel.getNotes());
                updateStatus.setValue(newSel.getStatus());
            }
        });
    }
    

    @FXML
    public void handleSaveNewCall() {
        CallRecord call = CallRecord.builder()
                .callerName(callerName.getText())
                .callerPhone(callerPhone.getText())
                .incidentLocation(incidentLocation.getText())
                .incidentType(incidentType.getValue())
                .notes(callNotes.getText())
                .status(CallRecord.Status.PENDING)
                .build();

        callRecordService.saveCall(call);
        clearNewCallForm();
        refreshTable();
    }

    @FXML
    public void handleUpdateCall() {
        CallRecord selected = callTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            callRecordService.updateCall(selected.getId(), updateNotes.getText(), updateStatus.getValue());
            refreshTable();
        }
    }

    private void refreshTable() {
        callList = FXCollections.observableArrayList(callRecordService.getAllCalls());
        callTable.setItems(callList);
    }

    private void clearNewCallForm() {
        callerName.clear();
        callerPhone.clear();
        incidentLocation.clear();
        incidentType.getSelectionModel().clearSelection();
        callNotes.clear();
    }
}