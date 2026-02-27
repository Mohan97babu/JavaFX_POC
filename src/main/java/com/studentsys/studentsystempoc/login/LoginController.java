package com.studentsys.studentsystempoc.login;

import com.studentsys.studentsystempoc.SceneManager;
import com.studentsys.studentsystempoc.utils.AppConstants;
import com.studentsys.studentsystempoc.utils.URLConstants;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.Glow;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;
    @FXML
    private Button loginButton;

    @FXML
    public void initialize(){
       passwordField.setOnKeyPressed(e -> {
           if(e.getCode() == KeyCode.ENTER){
               handleLogin();
           }
       });

       loginButton.setOnMouseEntered(e-> loginButton.setEffect(new Glow(0.6)));
       loginButton.setOnMouseExited(e-> loginButton.setEffect(null));

       usernameField.addEventFilter(KeyEvent.KEY_TYPED, event -> {
           if(!event.getCharacter().matches(AppConstants.ALPHA_ONLY_REGEX)){
               event.consume();
           }
       });
    }

    @FXML
    private void handleLogin(){
        if(usernameField.getText().equals(AppConstants.USERNAME) && passwordField.getText().equals(AppConstants.PASSWORD)){
            SceneManager.switchScene(URLConstants.DASHBOARD);
        }else{
            errorLabel.setText(AppConstants.ERROR_MESSAGE);
        }
    }

    @FXML
    private void handleClear(){
        usernameField.clear();
        passwordField.clear();
        errorLabel.setText("");
    }

}
