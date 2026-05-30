package com.example.laba2_5.view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

import java.util.function.Consumer;


public class ButtonPanelView extends GridPane {
    private Consumer<String> buttonClickHandler;

    public ButtonPanelView() {
        setHgap(5);
        setVgap(5);
        setPadding(new Insets(15));

        createButtons();
    }

    private void createButtons() {
        // 1 строка
        addButton("1", 0, 0);
        addButton("2", 1, 0);
        addButton("3", 2, 0);
        addButton("C", 3, 0);
        addButton("⌫", 4, 0);

        // 2 строка
        addButton("4", 0, 1);
        addButton("5", 1, 1);
        addButton("6", 2, 1);
        addButton("+", 3, 1);
        addButton("^", 4, 1);

        // 3 строка
        addButton("7", 0, 2);
        addButton("8", 1, 2);
        addButton("9", 2, 2);
        addButton("-", 3, 2);
        addButton("√", 4, 2, 1, 2);

        // 4 строка
        addButton(".", 0, 4);
        addButton("0", 1, 4);
        addButton("=", 2, 4);
        addButton("×", 3, 4);


        // 5 строка
        addButton("(", 3, 5);
        addButton(")", 4, 5);
    }

    private void addButton(String text, int col, int row) {
        addButton(text, col, row, 1, 1);
    }

    private void addButton(String text, int col, int row, int colspan, int rowspan) {
        Button button = new Button(text);
        button.setPrefSize(60, 60);
        button.setFont(javafx.scene.text.Font.font(18));
        GridPane.setConstraints(button, col, row, colspan, rowspan);

        button.setOnAction(e -> {
            if (buttonClickHandler != null) {
                buttonClickHandler.accept(text);
            }
        });

        getChildren().add(button);
    }

    public void setOnButtonClick(Consumer<String> handler) {
        this.buttonClickHandler = handler;
    }
}
