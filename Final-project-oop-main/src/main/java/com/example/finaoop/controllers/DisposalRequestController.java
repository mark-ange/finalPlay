package com.example.finaoop.controllers;

import com.example.finaoop.database.DataStore;
import com.example.finaoop.models.DisposalRequest; // IMPORT THE CORRECT MODEL
import com.example.finaoop.models.User;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate; // For date
import java.util.UUID; // For unique ID

public class DisposalRequestController {

    @FXML private TextField locationField;
    @FXML private ComboBox<String> wasteTypeBox;
    @FXML private TextArea descriptionArea;
    @FXML private Label statusLabel;
    @FXML private TableView<DisposalRequest> latestRequestsTable;
    @FXML private TableColumn<DisposalRequest, String> locationCol;
    @FXML private TableColumn<DisposalRequest, String> typeCol;
    @FXML private TableColumn<DisposalRequest, String> statusCol;

    @FXML
    private void initialize() {
        wasteTypeBox.getItems().addAll("Plastic", "Metal", "Glass", "Organic", "Electronic", "Other");

        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Load requests from DataStore
        latestRequestsTable.setItems(DataStore.getAllRequests());
    }

    @FXML
    private void uploadPhoto() {
        statusLabel.setText("Upload photo clicked (feature not implemented).");
    }

    @FXML
    private void submitRequest() {
        String location = locationField.getText();
        String type = wasteTypeBox.getValue();
        String description = descriptionArea.getText();

        if (location.isEmpty() || type == null || description.isEmpty()) {
            statusLabel.setText("Please fill all fields!");
            return;
        }

        // Get the logged-in user
        User currentUser = DataStore.getCurrentUser();
        if (currentUser == null) {
            statusLabel.setText("Error: Not logged in!");
            return;
        }

        String email = currentUser.getEmail();
        String id = UUID.randomUUID().toString().substring(0, 8); // Create a random ID
        String date = LocalDate.now().toString(); // Get today's date

        // Create the new, correct DisposalRequest object from your model
        DisposalRequest newRequest = new DisposalRequest(
                id, email, location, type, description, date, "Pending"
        );

        DataStore.addRequest(newRequest);

        // Refresh the table
        latestRequestsTable.setItems(DataStore.getAllRequests());
        latestRequestsTable.refresh();

        statusLabel.setText("Request submitted successfully!");
        locationField.clear();
        wasteTypeBox.getSelectionModel().clearSelection();
        descriptionArea.clear();
    }

    // IMPORTANT: The old "public static class DisposalRequest" that was here is GONE.
}