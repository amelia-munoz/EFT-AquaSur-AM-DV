module com.example.etaquasuramdv {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.etaquasuramdv to javafx.fxml;
    exports com.example.etaquasuramdv;
    exports com.example.etaquasuramdv.controller;
    opens com.example.etaquasuramdv.controller to javafx.fxml;
    exports com.example.etaquasuramdv.aplicacion;
    opens com.example.etaquasuramdv.aplicacion to javafx.fxml;
}