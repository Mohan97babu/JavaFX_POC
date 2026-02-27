module com.studentsys.studentsystempoc {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.studentsys.studentsystempoc.login to javafx.fxml;
    opens com.studentsys.studentsystempoc.dashboard to javafx.fxml;
    opens com.studentsys.studentsystempoc.student to javafx.fxml;
    opens com.studentsys.studentsystempoc.reports to javafx.fxml;
    exports com.studentsys.studentsystempoc;
}