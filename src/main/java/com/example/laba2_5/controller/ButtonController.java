package com.example.laba2_5.controller;

import com.example.laba2_5.view.ButtonPanelView;

public class ButtonController {
    private final CalculatorController calculatorController;
    private final ButtonPanelView buttonPanelView;

    public ButtonController(CalculatorController calculatorController, ButtonPanelView buttonPanelView) {
        this.calculatorController = calculatorController;
        this.buttonPanelView = buttonPanelView;

        initializeButtonHandlers();
    }

    private void initializeButtonHandlers() {
        buttonPanelView.setOnButtonClick(this::handleButtonClick);
    }

    private void handleButtonClick(String buttonText) {
        switch (buttonText) {
            case "0": case "1": case "2": case "3": case "4":
            case "5": case "6": case "7": case "8": case "9":
            case ".":
                handleNumber(buttonText);
                break;

            case "+": case "-": case "^": case "√":
                handleOperator(buttonText);
                break;
            case "×":
                handleOperator("*");
                break;

            case "(":
                handleFunction("PAREN_LEFT");
                break;
            case ")":
                handleFunction("PAREN_RIGHT");
                break;
            case "C":
                handleFunction("CLEAR");
                break;
            case "⌫":
                handleFunction("DELETE");
                break;
            case "=":
                handleFunction("EQUALS");
                break;
        }
    }

    private void handleNumber(String number) {
        calculatorController.appToExpression(number);
    }

    private void handleOperator(String operator) {
        calculatorController.appToExpression(operator);
    }

    private void handleFunction(String function) {
        switch (function) {
            case "CLEAR":
                calculatorController.clearExpression();
                break;
            case "DELETE":
                calculatorController.deleteLast();
                break;
            case "EQUALS":
                calculatorController.evaluateExpression();
                break;
            case "PAREN_LEFT":
                calculatorController.appToExpression("(");
                break;
            case "PAREN_RIGHT":
                calculatorController.appToExpression(")");
                break;
        }
    }
}
