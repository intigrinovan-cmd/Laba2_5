package com.example.laba2_5.controller;

import com.example.laba2_5.view.ButtonPanelView;

public class ButtonController {
    private final CalculatorController calculatorController;

    public ButtonController(CalculatorController calculatorController, ButtonPanelView buttonPanelView) {
        this.calculatorController = calculatorController;
        buttonPanelView.setOnButtonClick(this::handleButtonClick);
    }

    private void handleButtonClick(String buttonText) {
        switch (buttonText) {
            case "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "." -> calculatorController.appToExpression(buttonText);
            case "+", "-", "^", "√" -> calculatorController.appToExpression(buttonText);
            case "×" -> calculatorController.appToExpression("*");
            case "(" -> calculatorController.appToExpression("(");
            case ")" -> calculatorController.appToExpression(")");
            case "C" -> calculatorController.clearExpression();
            case "⌫" -> calculatorController.deleteLast();
            case "=" -> calculatorController.evaluateExpression();
        }
    }
}