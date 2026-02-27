package com.studentsys.studentsystempoc;

import com.studentsys.studentsystempoc.utils.AppConstants;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class SceneManager {

    private static Stage stage;

    public static void setStage(Stage s){
        stage = s;
    }

    public static void switchScene(String fxmlPath){
        URL resource = SceneManager.class.getResource(fxmlPath);
        if (resource == null) {
            throw new RuntimeException(AppConstants.FXML_NOT_FOUND);
        }
        try{
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxmlPath));
            Scene scene = new Scene(loader.load(),900,600);
            stage.setScene(scene);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
