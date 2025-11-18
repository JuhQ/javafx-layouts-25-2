package org.example;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HVBoxDemo extends Application {

    public void start(Stage stage) {
        HBox layout1 = new HBox();
        VBox layout = new VBox();

        Button[] buttons1 = new Button[12];

        for (int i = 0; i < 12; i++) {
            buttons1[i] = new Button("" + (i + 1));
            layout1.getChildren().add(buttons1[i]);
        }

        layout.getChildren().add(layout1);

        Button[] buttons = new Button[12];

        for (int i = 0; i < 12; i++) {
            buttons[i] = new Button("" + (i + 1));
            layout.getChildren().add(buttons[i]);
        }

        Scene view = new Scene(layout);

        stage.setScene(view);
        stage.show();
    }
}
