package com.studentsys.studentsystempoc.dashboard;

import com.studentsys.studentsystempoc.SceneManager;
import com.studentsys.studentsystempoc.utils.AppConstants;
import com.studentsys.studentsystempoc.utils.URLConstants;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;

public class DashboardController {
    @FXML
    private ListView<String> notficationList;

    @FXML
    public void initialize(){
        notficationList.getItems().addAll(AppConstants.NOTIF_EXAM,AppConstants.NOTIF_NEW_COURSE,AppConstants.NOTIF_HOLIDAY);

        notficationList.setOnMouseClicked(e -> {
            if(e.getClickCount() == 2){
                String selected = notficationList.getSelectionModel().getSelectedItem();
                new Alert(Alert.AlertType.INFORMATION,selected).show();
            }
        });

        ContextMenu menu = new ContextMenu();
        MenuItem deleteItem = new MenuItem(AppConstants.MENU_DELETE);
        deleteItem.setOnAction(e -> notficationList.getItems().remove(notficationList.getSelectionModel().getSelectedItem()));
        menu.getItems().add(deleteItem);
        notficationList.setContextMenu(menu);
    }

    @FXML
    private void goStudent(){
        SceneManager.switchScene(URLConstants.STUDENT_FORM);
    }

    @FXML
    private void goReports(){
        SceneManager.switchScene(URLConstants.REPORTS);
    }

    @FXML
    private void logout(){
        SceneManager.switchScene(URLConstants.LOGIN);
    }
}
