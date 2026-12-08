package com.example.cmsc23mpranarubinas.controller;

import java.net.URL;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import com.example.cmsc23mpranarubinas.util.SoundManager;
import javafx.scene.control.Button;

//   Controls the start screen, button hover/click states, and intro background video
public class StartController {

    private static final String IMAGES = "/com/example/cmsc23mpranarubinas/images/";
    private static final String MEDIA = "/com/example/cmsc23mpranarubinas/media/";

    @FXML private StackPane root;
    @FXML private MediaView backgroundView;
    @FXML private ImageView startButtonImage;
    @FXML private Button startButton;

    private MediaPlayer player;
    private Image normalImage;
    private Image hoverImage;

    @FXML
    public void initialize() {
        System.out.println("[video] initialize called");

        normalImage = loadImage("start_button.png");
        hoverImage = loadImage("start_button_hover.png");
        startButtonImage.setImage(normalImage);
        SoundManager.addButtonSounds(startButton);

        setUpBackgroundVideo();
    }

    private Image loadImage(String fileName) {
        URL url = getClass().getResource(IMAGES + fileName);
        if (url == null) {
            System.err.println("Image not found: " + fileName);
            return null;
        }
        return new Image(url.toExternalForm());
    }

    //   Sets up and plays the looping start screen background video
    private void setUpBackgroundVideo() {
        System.out.println("[video] setUpBackgroundVideo called");

        URL video = getClass().getResource(MEDIA + "start_bg.mp4");
        System.out.println("[video] url = " + video);
        if (video == null) {
            System.err.println("[video] Video file not found - check the name and folder.");
            return;
        }

        try {
            Media media = new Media(video.toExternalForm());
            media.setOnError(() -> System.err.println("[video] Media error: " + media.getError()));

            player = new MediaPlayer(media);
            player.setOnError(() -> System.err.println("[video] Player error: " + player.getError()));
            player.setOnReady(() -> System.out.println("[video] ready: size = "
                    + media.getWidth() + "x" + media.getHeight()
                    + ", duration = " + media.getDuration()));
            player.setOnPlaying(() -> System.out.println("[video] playing"));
            player.statusProperty().addListener((obs, oldStatus, newStatus) ->
                    System.out.println("[video] status: " + newStatus));

            player.setCycleCount(MediaPlayer.INDEFINITE);   // video will loop forever

            backgroundView.setMediaPlayer(player);
            backgroundView.setPreserveRatio(true);   // game won't stretch even when set to full screen
            backgroundView.fitWidthProperty().bind(root.widthProperty());
            backgroundView.fitHeightProperty().bind(root.heightProperty());

            player.play();
        } catch (Exception e) {
            System.err.println("[video] Could not load video: " + e);
        }
    }

    @FXML
    private void onButtonHover() {
        if (hoverImage != null) {
            startButtonImage.setImage(hoverImage);
        }
    }

    @FXML
    private void onButtonExit() {
        if (normalImage != null) {
            startButtonImage.setImage(normalImage);
        }
    }

    //   Cleans up start screen resources, opens the game screen, and stops the theme sound
    @FXML
    private void onStartClicked() throws IOException {
        System.out.println("Start button clicked!");
        cleanup();
        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/example/cmsc23mpranarubinas/view/GameView.fxml"));
        root.getScene().setRoot(loader.load());
        SoundManager.stop(SoundManager.Sound.THEME);
    }


    public void cleanup() {
        if(backgroundView != null) {
            backgroundView.fitWidthProperty().unbind();
            backgroundView.fitHeightProperty().unbind();
            backgroundView.setMediaPlayer(null);
        }
        if (player != null) {
            player.stop();
            player.dispose();
            player = null;
        }
    }
}