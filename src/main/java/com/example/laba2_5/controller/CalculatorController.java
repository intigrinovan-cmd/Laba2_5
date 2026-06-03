package com.example.laba2_5.controller;

import com.example.laba2_5.model.ExpressionTree;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CalculatorController {
    private ExpressionTree expressionTree;
    private String currentExpression;
    private final StringProperty currentExpressionProperty;
    private final StringProperty currentResultProperty;

    public CalculatorController() {
        this.currentExpression = "";
        this.expressionTree = new ExpressionTree("");
        this.currentExpressionProperty = new SimpleStringProperty("");
        this.currentResultProperty = new SimpleStringProperty("0");
    }

    public void appToExpression(String input) {
        currentExpression += input;
        expressionTree = new ExpressionTree(currentExpression);
        updateDisplay();
    }

    public void clearExpression() {
        currentExpression = "";
        expressionTree = new ExpressionTree("");
        currentExpressionProperty.set("");
        currentResultProperty.set("0");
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
            currentResultProperty.set(String.valueOf(result));
            currentExpressionProperty.set(currentExpression + " = " + result);
            currentExpression = String.valueOf(result);
            expressionTree = new ExpressionTree(currentExpression);
        } else {
            currentResultProperty.set("Error");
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
        currentExpressionProperty.set(currentExpression);
        if (currentExpression.isEmpty()) {
            currentResultProperty.set("0");
            return;
        }
        Double partialResult = evaluatePartial();
        if (partialResult != null) {
            currentResultProperty.set(String.valueOf(partialResult));
        } else {
            currentResultProperty.set("");
        }
    }

    public StringProperty getCurrentExpressionProperty() {
        return currentExpressionProperty;
    }

    public StringProperty getCurrentResultProperty() {
        return currentResultProperty;
    }
}