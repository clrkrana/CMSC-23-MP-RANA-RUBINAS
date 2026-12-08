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
import com.example.cmsc23mpranarubinas.util.SoundManager;
import javafx.scene.control.Button;

//   Handles the end screen for winning and losing
public class EndController {

    private static final String VIEW = "/com/example/cmsc23mpranarubinas/view/";
    private static final String MEDIA = "/com/example/cmsc23mpranarubinas/media/";

    @FXML private StackPane root;
    @FXML private MediaView backgroundView;
    @FXML private Label titleLabel;
    @FXML private Label messageLabel;
    @FXML private Label prizeLabel;
    @FXML private Button playAgainButton;

    private VideoBackground video;

    @FXML
    public void initialize() {
        //   Plays the background video along with button sounds
        video = new VideoBackground(backgroundView, root);
        video.play(MEDIA + "game_bg.mp4");
        SoundManager.addButtonSounds(playAgainButton);
    }

    //   Shows win or game over text and the prize accumulated
    public void setResult(boolean won, int prize) {
        SoundManager.stop(SoundManager.Sound.WRONG, SoundManager.Sound.CORRECT);
        SoundManager.play(won ? SoundManager.Sound.WIN : SoundManager.Sound.GAME_OVER);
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
        SoundManager.stop(SoundManager.Sound.WIN, SoundManager.Sound.GAME_OVER);
        try {
            //   Redirects back to game screen
            Parent gameRoot = FXMLLoader.load(getClass().getResource(VIEW + "GameView.fxml"));
            video.stop();
            root.getScene().setRoot(gameRoot);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
