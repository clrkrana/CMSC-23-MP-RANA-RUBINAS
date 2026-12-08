package com.example.cmsc23mpranarubinas.util;

import java.net.URL;
import javafx.scene.layout.Region;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

/**
 * Plays a looping, muted video behind a screen.
 * Shared by the Game and End screens so the video code is written only once.
 */
public class VideoBackground {

    private final MediaView view;
    private final Region root;
    private MediaPlayer player;

    /**
     * @param view the MediaView in the FXML
     * @param root the screen's root pane; the video stretches to its size
     */
    public VideoBackground(MediaView view, Region root) {
        this.view = view;
        this.root = root;
    }

    /** @param resourcePath for example "/com/example/cmsc23mpranarubinas/media/game_bg.mp4" */
    public void play(String resourcePath) {
        URL video = getClass().getResource(resourcePath);
        if (video == null) {
            System.err.println("[video] Not found: " + resourcePath);
            return;
        }
        try {
            player = new MediaPlayer(new Media(video.toExternalForm()));
            player.setCycleCount(MediaPlayer.INDEFINITE);   // loop forever
            player.setMute(true);

            view.setMediaPlayer(player);
            view.setPreserveRatio(false);                   // stretch to fill the window
            view.fitWidthProperty().bind(root.widthProperty());
            view.fitHeightProperty().bind(root.heightProperty());
            player.play();
        } catch (Exception e) {
            System.err.println("[video] Could not load video: " + e);
        }
    }

    /** Releases the video. Call this before leaving the screen. */
    public void stop() {
        view.fitWidthProperty().unbind();
        view.fitHeightProperty().unbind();
        view.setMediaPlayer(null);
        if (player != null) {
            player.stop();
            player.dispose();
            player = null;
        }
    }
}