module com.example.etaquasuramdv {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;


    opens com.example.etaquasuramdv to javafx.fxml;
    exports com.example.etaquasuramdv;
    exports com.example.etaquasuramdv.controller;
    opens com.example.etaquasuramdv.controller to javafx.fxml;
    opens com.example.etaquasuramdv.model to javafx.base;
}