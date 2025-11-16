package com.example.finaoop.controllers;

import com.example.finaoop.database.DataStore;
import com.example.finaoop.models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;

import java.io.File;

public class ProfileController {

    @FXML private Label nameLabel;
    @FXML private Label emailLabel;
    @FXML private Label phoneLabel; // In your FXML
    @FXML private Label typeLabel;  // Not in your FXML, but we'll ignore it
    @FXML private Label ageLabel; // In your FXML
    @FXML private Label addressLabel; // In your FXML
    @FXML private Circle profileCircle;
    @FXML private ImageView profileImage; // Not in your FXML

    @FXML
    private void initialize() {
        // Load the currently logged-in user
        User currentUser = DataStore.getCurrentUser();

        if (currentUser != null) {
            // Set data from the User object
            nameLabel.setText(currentUser.getFullName());
            emailLabel.setText(currentUser.getEmail());

            // These fields are not in your User model, so we'll set static text
            phoneLabel.setText("+63 912 345 6789");
            ageLabel.setText("Age: 25");
            addressLabel.setText("Address: 123 Green St, Davao");

        } else {
            // Failsafe in case user is not found (e.g., app started on profile page)
            nameLabel.setText("Error: User Not Found");
            emailLabel.setText("error@example.com");
        }
    }

    @FXML
    private void onChangePicture() {
        // This code for changing picture is fine
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Profile Picture");
        fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );

        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            Image image = new Image(file.toURI().toString());
            // Apply to Circle
            if (profileCircle != null) profileCircle.setFill(new ImagePattern(image));
        }
    }
}