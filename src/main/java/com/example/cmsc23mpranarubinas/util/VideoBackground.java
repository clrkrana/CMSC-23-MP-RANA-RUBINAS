package com.example.cmsc23mpranarubinas.util;

import java.net.URL;
import javafx.scene.layout.Region;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

public class VideoBackground {

    private final MediaView view;
    private final Region root;
    private MediaPlayer player;

    public VideoBackground(MediaView view, Region root) {
        this.view = view;
        this.root = root;
    }

    public void play(String resourcePath) {
        URL video = getClass().getResource(resourcePath);
        if (video == null) {
            System.err.println("[video] Not found: " + resourcePath);
            return;
        }
        try {
            player = new MediaPlayer(new Media(video.toExternalForm()));
            player.setCycleCount(MediaPlayer.INDEFINITE);   // video will loop forever
            player.setMute(true);

            view.setMediaPlayer(player);
            view.setPreserveRatio(true);   // game won't stretch even when set to full screen
            view.fitWidthProperty().bind(root.widthProperty());
            view.fitHeightProperty().bind(root.heightProperty());
            player.play();
        } catch (Exception e) {
            System.err.println("[video] Could not load video: " + e);
        }
    }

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