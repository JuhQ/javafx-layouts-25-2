package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class BorderPaneExample extends Application {

    @Override
    public void start(Stage window) {
        BorderPane layout = new BorderPane();

        Button topButton = new Button("1234");
        Button rightButton = new Button("1234");
        Button bottomButton = new Button("1234");
        Button leftButton = new Button("1234");
        Button centerButton = new Button("1234");

        layout.setTop(topButton);
        layout.setBottom(bottomButton);
        layout.setCenter(centerButton);


        layout.setRight(rightButton);
        layout.setLeft(leftButton);

        layout.setAlignment(rightButton, Pos.CENTER);
        layout.setAlignment(leftButton, Pos.CENTER);
        layout.setAlignment(topButton, Pos.CENTER);
        layout.setAlignment(bottomButton, Pos.CENTER);

        Scene view = new Scene(layout);


        window.setScene(view);
        window.show();
    }

}