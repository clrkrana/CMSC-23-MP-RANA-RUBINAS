package com.example.cmsc23mpranarubinas;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.example.cmsc23mpranarubinas.util.SoundManager;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view/StartView.fxml"));
        Scene scene = new Scene(loader.load(), 1100, 700);

        stage.setTitle("Who Wants to Be a Millionaire?");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
        SoundManager.play(SoundManager.Sound.THEME);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
