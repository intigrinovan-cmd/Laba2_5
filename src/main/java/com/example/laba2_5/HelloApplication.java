package com.example.laba2_5;

import com.example.laba2_5.controller.MainController;
import javafx.application.Application;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        new MainController(stage);
    }

    public static void main(String[] args) {
        launch();
    }
}