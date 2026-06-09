package com.example.laba2_5.view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import java.util.function.Consumer;

public class ButtonPanelView {
    private final GridPane gridPane;
    private Consumer<String> buttonClickHandler;

    public ButtonPanelView() {
        this.gridPane = new GridPane();
        gridPane.setHgap(5);
        gridPane.setVgap(5);
        gridPane.setPadding(new Insets(15));
        createButtons();
    }

    // Геттер, чтобы CalculatorView мог забрать эту панель и положить в VBox
    public GridPane getPanel() {
        return gridPane;
    }

    public void setOnButtonClick(Consumer<String> handler) {
        this.buttonClickHandler = handler;
    }

    private void createButtons() {
        addButton("7", 0, 0); addButton("8", 1, 0); addButton("9", 2, 0); addButton("C", 3, 0); addButton("⌫", 4, 0);
        addButton("4", 0, 1); addButton("5", 1, 1); addButton("6", 2, 1); addButton("+", 3, 1); addButton("^", 4, 1);
        addButton("1", 0, 2); addButton("2", 1, 2); addButton("3", 2, 2); addButton("-", 3, 2); addButton("√", 4, 2);
        addButton(".", 0, 3); addButton("0", 1, 3); addButton("=", 2, 3); addButton("×", 3, 3); addButton("(", 4, 3);
        addButton(")", 4, 4);
    }

    private void addButton(String text, int col, int row) {
        Button button = new Button(text);
        button.setPrefSize(60, 60);
        button.setFont(Font.font(18));
        GridPane.setConstraints(button, col, row, 1, 1);

        button.setOnAction(e -> {
            if (buttonClickHandler != null) {
                buttonClickHandler.accept(text);
            }
        });

        gridPane.getChildren().add(button);
    }
}