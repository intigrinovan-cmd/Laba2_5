package com.example.laba2_5;

import com.example.laba2_5.controller.ButtonController;
import com.example.laba2_5.controller.CalculatorController;
import com.example.laba2_5.view.CalculatorView;
import javafx.application.Application;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        CalculatorView view = new CalculatorView(stage);

        CalculatorController calculatorController = new CalculatorController(view.getDisplayView());

        new ButtonController(calculatorController, view.getButtonPanel());

        view.show();
    }

    public static void main(String[] args) {
        launch();
    }
}