package com.example.laba2_5.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class DisplayView extends VBox {
    private final Label expressionLabel;
    private final Label resultLabel;

    public DisplayView() {
        setPadding(new Insets(10));
        setSpacing(5);
        setAlignment(Pos.CENTER_RIGHT);

        expressionLabel = new Label("");
        expressionLabel.setFont(Font.font(18));
        expressionLabel.setMaxWidth(Double.MAX_VALUE);
        expressionLabel.setAlignment(Pos.CENTER_RIGHT);

        resultLabel = new Label("");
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