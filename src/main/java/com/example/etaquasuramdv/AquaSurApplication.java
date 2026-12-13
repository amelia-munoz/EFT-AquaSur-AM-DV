package com.example.etaquasuramdv;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AquaSurApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AquaSurApplication.class.getResource("aquasur-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 690);
        stage.setTitle("AquaSur");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
