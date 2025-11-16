package com.example.finaoop.controllers;

import com.example.finaoop.database.DataStore;
import com.example.finaoop.models.DisposalRequest; // IMPORT THE CORRECT MODEL
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

// Note: The class name matches the new file name
public class AdminDasboardController {

    @FXML private TableView<DisposalRequest> reportsTable;
    @FXML private TableColumn<DisposalRequest, String> colLocation;
    @FXML private TableColumn<DisposalRequest, String> colType;
    @FXML private TableColumn<DisposalRequest, String> colStatus;

    // You should add these columns to your admin_dashboard.fxml
    // @FXML private TableColumn<DisposalRequest, String> colId;
    // @FXML private TableColumn<DisposalRequest, String> colDate;
    // @FXML private TableColumn<DisposalRequest, String> colEmail;

    @FXML
    private void initialize() {
        // These property names must match DisposalRequest.java
        colLocation.setCellValueFactory(new PropertyValueFactory<>("location"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        // colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        // colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        // colEmail.setCellValueFactory(new PropertyValueFactory<>("requesterEmail"));

        reportsTable.setItems(DataStore.getAllRequests());
    }

    @FXML
    private void logout(ActionEvent event) throws IOException {
        Stage stage = (Stage) reportsTable.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/citizen_login.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        stage.setScene(scene);
    }
}