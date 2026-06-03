package com.example.laba2_5.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;

public class DisplayView extends VBox {
    private final Label expressionLabel;
    private final Label resultLabel;

    public DisplayView() {
        setPadding(new Insets(15));
        setSpacing(8);
        setAlignment(Pos.CENTER_RIGHT);
        setStyle("-fx-background-color: #F5F5F5; -fx-border-color: #E0E0E0; -fx-border-width: 0 0 1 0;");

        expressionLabel = new Label("");
        expressionLabel.setFont(Font.font("Segoe UI", 16));
        expressionLabel.setTextFill(Color.GRAY);
        expressionLabel.setMaxWidth(Double.MAX_VALUE);
        expressionLabel.setAlignment(Pos.CENTER_RIGHT);

        resultLabel = new Label("0");
        resultLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        resultLabel.setMaxWidth(Double.MAX_VALUE);
        resultLabel.setAlignment(Pos.CENTER_RIGHT);

        getChildren().addAll(expressionLabel, resultLabel);
    }

    public void updateExpression(String expression) {
        expressionLabel.setText(expression);
    }

    public void updateResult(String result) {
        resultLabel.setText(result);
    }
}