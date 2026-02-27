package com.studentsys.studentsystempoc.student;

import com.studentsys.studentsystempoc.SceneManager;
import com.studentsys.studentsystempoc.utils.AppConstants;
import com.studentsys.studentsystempoc.utils.URLConstants;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class StudentFormController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private ChoiceBox<String> courseChoice;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {

        courseChoice.getItems().addAll(AppConstants.JAVA, AppConstants.SPRING, AppConstants.JAVAFX);

        // Real-time email validation
        emailField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches(AppConstants.EMAIL_REGEX)) {
                emailField.setStyle("-fx-border-color:red;");
            } else {
                emailField.setStyle("-fx-border-color:green;");
            }
        });
    }

    @FXML
    private void handleSubmit() {
        if (nameField.getText().isEmpty() ||
                emailField.getText().isEmpty()) {

            statusLabel.setText(AppConstants.ERROR_FILL_ALL);
        } else {
            statusLabel.setText(AppConstants.STUDENT_ADDED);
        }
    }

    @FXML
    private void handleBack(){
        SceneManager.switchScene(URLConstants.DASHBOARD);
    }

    @FXML
    private void handleReset() {
        nameField.clear();
        emailField.clear();
        statusLabel.setText("");
    }
}
