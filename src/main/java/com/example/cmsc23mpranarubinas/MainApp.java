package com.example.cmsc23mpranarubinas;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label ("Hello, Millionaire!");
        Scene scene = new Scene(new StackPane(label), 1100, 700);

        stage.setTitle("Who Wants to Be a Millionaire?");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
