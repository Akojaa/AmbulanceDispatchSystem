/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.ambulance_dispatch.controller;

import com.example.ambulance_dispatch.model.Ambulance;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
/**
 *
 * @author akuecyel
 */
public class DashboardController {

    @FXML
    private TableView<Ambulance> ambulanceTable;

    @FXML
    private TableColumn<Ambulance, Long> idColumn;

    @FXML
    private TableColumn<Ambulance, String> statusColumn;

    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAmbulanceData();
    }

    private void loadAmbulanceData() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:8080/api/ambulances"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            List<Ambulance> ambulances = mapper.readValue(response.body(), new TypeReference<>() {});
            ambulanceTable.getItems().setAll(ambulances);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
