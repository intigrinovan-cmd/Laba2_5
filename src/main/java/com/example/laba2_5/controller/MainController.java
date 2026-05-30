package com.example.laba2_5.controller;

import com.example.laba2_5.view.CalculatorView;
import javafx.stage.Stage;

public class MainController {
    private final CalculatorView view;
    private final CalculatorController calculatorController;
    private final ButtonController buttonController;

    public MainController(Stage stage) {
        this.view = new CalculatorView(stage);
        this.calculatorController = new CalculatorController();
        this.buttonController = new ButtonController(calculatorController, view.getButtonPanel());

        initialize();
    }

    private void initialize() {

        calculatorController.getCurrentExpressionProperty().addListener(
                (obs, oldVal, newVal) -> view.getDisplayView().updateExpression(newVal)
        );

        calculatorController.getCurrentResultProperty().addListener(
                (obs, oldVal, newVal) -> view.getDisplayView().updateResult(newVal)
        );

        view.show();
    }
}
