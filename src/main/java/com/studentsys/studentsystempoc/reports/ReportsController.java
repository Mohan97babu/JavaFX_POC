package com.studentsys.studentsystempoc.reports;

import com.studentsys.studentsystempoc.SceneManager;
import com.studentsys.studentsystempoc.utils.AppConstants;
import com.studentsys.studentsystempoc.utils.URLConstants;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;

public class ReportsController {
    @FXML private BarChart<String, Number> barChart;

    @FXML
    public void initialize() {
        loadData();
    }

    @FXML
    private void refreshChart() {
        barChart.getData().clear();
        loadData();
    }

    @FXML
    private void handleBack(){
        SceneManager.switchScene(URLConstants.DASHBOARD);
    }

    private void loadData() {

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>(AppConstants.JAVA, 30));
        series.getData().add(new XYChart.Data<>(AppConstants.SPRING, 20));
        series.getData().add(new XYChart.Data<>(AppConstants.JAVAFX, 15));

        barChart.getData().add(series);
    }
}
