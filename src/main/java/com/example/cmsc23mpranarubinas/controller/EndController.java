package com.example.cmsc23mpranarubinas.controller;

import com.example.cmsc23mpranarubinas.model.PrizeLadder;
import com.example.cmsc23mpranarubinas.util.VideoBackground;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.media.MediaView;

/** Controller for EndView.fxml: the Game Over / You Win screen. */
public class EndController {

    private static final String VIEW = "/com/example/cmsc23mpranarubinas/view/";
    private static final String MEDIA = "/com/example/cmsc23mpranarubinas/media/";

    @FXML private StackPane root;
    @FXML private MediaView backgroundView;
    @FXML private Label titleLabel;
    @FXML private Label messageLabel;
    @FXML private Label prizeLabel;

    private VideoBackground video;

    @FXML
    public void initialize() {
        video = new VideoBackground(backgroundView, root);
        video.play(MEDIA + "game_bg.mp4");
    }

    /** Called by GameController right after loading this screen. */
    public void setResult(boolean won, int prize) {
        if (won) {
            titleLabel.setText("CONGRATULATIONS!");
            titleLabel.getStyleClass().add("end-win");
            messageLabel.setText("You answered every question correctly and won");
        } else {
            titleLabel.setText("GAME OVER");
            titleLabel.getStyleClass().add("end-lose");
            messageLabel.setText("You walk away with");
        }
        prizeLabel.setText(PrizeLadder.formatAmount(prize));
    }

    @FXML
    private void onPlayAgainClicked() {
        try {
            Parent gameRoot = FXMLLoader.load(getClass().getResource(VIEW + "GameView.fxml"));
            video.stop();
            root.getScene().setRoot(gameRoot);   // a fresh GameView means a fresh GameEngine
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
