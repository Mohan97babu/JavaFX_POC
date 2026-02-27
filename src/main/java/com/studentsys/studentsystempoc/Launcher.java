package com.studentsys.studentsystempoc;

import com.studentsys.studentsystempoc.utils.AppConstants;
import com.studentsys.studentsystempoc.utils.URLConstants;
import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application {
    @Override
    public void start(Stage stage){
        SceneManager.setStage(stage);
        SceneManager.switchScene(URLConstants.LOGIN);
        stage.setTitle(AppConstants.APP_TITLE);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
