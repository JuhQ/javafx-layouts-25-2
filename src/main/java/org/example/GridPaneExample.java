package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class GridPaneExample extends Application {

    @Override
    public void start(Stage stage) {
        GridPane layout = new GridPane();

        Button button1 = new Button("TOP LEFT");
        Button button2 = new Button("TOP RIGHT");
        Button button3 = new Button("BOTTOM LEFT");
        Button button4 = new Button("BOTTOM RIGHT");
        Button button5 = new Button("MIDDLE (with long text)");
        Button button_to_index6 = new Button("MIDDLE index 6 (with long text)");
        Button button_to_index7 = new Button("MIDDLE index 7 (with long text)");

        layout.add(button1, 0, 0);
        layout.add(button2, 1, 0);
        layout.add(button3, 0, 98, 2, 1);
        layout.add(button4, 1, 1);
        layout.add(button5, 0, 2, 2, 1);
        layout.add(button_to_index7, 1, 7);
        layout.add(button_to_index6, 1, 100);

        Scene view = new Scene(layout);

        stage.setScene(view);
        stage.show();
    }
}