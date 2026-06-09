package com.example.laba2_5.view;

import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculatorView {
    private final Stage stage;
    private final DisplayView displayView;
    private final ButtonPanelView buttonPanel;

    public CalculatorView(Stage stage) {
        this.stage = stage;
        this.displayView = new DisplayView();
        this.buttonPanel = new ButtonPanelView();
    }

    public void show() {
        VBox root = new VBox();
        root.setSpacing(10);
        root.getChildren().addAll(displayView, buttonPanel.getPanel());

        Scene scene = new Scene(root, 350, 450);

        stage.setTitle("lab2_5");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public DisplayView getDisplayView() {
        return displayView;
    }
    public ButtonPanelView getButtonPanel() {
        return buttonPanel;
    }
}