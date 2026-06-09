package com.example.laba2_5.controller;

import com.example.calculatorcore.model.ExpressionTree;
import com.example.laba2_5.view.DisplayView;

public class CalculatorController {
    private final DisplayView displayView; // Прямая связь с View
    private ExpressionTree expressionTree;
    private String currentExpression;

    public CalculatorController(DisplayView displayView) {
        this.displayView = displayView;
        this.currentExpression = "";
        this.expressionTree = new ExpressionTree("");
    }

    public void appToExpression(String input) {
        currentExpression += input;
        expressionTree = new ExpressionTree(currentExpression);
        updateDisplay();
    }

    public void clearExpression() {
        currentExpression = "";
        expressionTree = new ExpressionTree("");
        displayView.updateExpression("");
        displayView.updateResult("0");
    }

    public void deleteLast() {
        if (!currentExpression.isEmpty()) {
            currentExpression = currentExpression.substring(0, currentExpression.length() - 1);
            expressionTree = new ExpressionTree(currentExpression);
            updateDisplay();
        }
    }

    public void evaluateExpression() {
        if (currentExpression.isEmpty()) return;
        Double result = evaluate();
        if (result != null) {
            displayView.updateResult(String.valueOf(result));
            displayView.updateExpression(currentExpression + " = " + result);
            currentExpression = String.valueOf(result);
            expressionTree = new ExpressionTree(currentExpression);
        } else {
            displayView.updateResult("Error");
        }
    }

    private Double evaluate() {
        if (expressionTree.isValid()) {
            try {
                return expressionTree.evaluate();
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }

    private Double evaluatePartial() {
        if (expressionTree.isValid() && isCompleteExpression()) {
            try {
                return expressionTree.evaluate();
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }

    private boolean isCompleteExpression() {
        String expr = currentExpression.trim();
        if (expr.isEmpty()) return false;
        char lastChar = expr.charAt(expr.length() - 1);
        return Character.isDigit(lastChar) || lastChar == ')';
    }

    private void updateDisplay() {
        displayView.updateExpression(currentExpression);
        if (currentExpression.isEmpty()) {
            displayView.updateResult("0");
            return;
        }
        Double partialResult = evaluatePartial();
        if (partialResult != null) {
            displayView.updateResult(String.valueOf(partialResult));
        } else {
            displayView.updateResult("");
        }
    }
}