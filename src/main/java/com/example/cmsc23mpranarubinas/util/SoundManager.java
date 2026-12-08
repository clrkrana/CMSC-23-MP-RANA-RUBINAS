package com.example.cmsc23mpranarubinas.util;

import java.net.URL;
import java.util.EnumMap;
import java.util.Map;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.AudioClip;

public class SoundManager {

    private static final String FOLDER = "/com/example/cmsc23mpranarubinas/sounds/";

    public enum Sound {
        THEME("theme.mp3"),
        HOVER("hover.wav"),
        CLICK("click.wav"),
        CORRECT("correct.mp3"),
        WRONG("wrong.mp3"),
        FIFTY_FIFTY("fifty_fifty.mp3"),
        PHONE("phone.mp3"),
        AUDIENCE("audience.mp3"),
        GAME_OVER("game_over.mp3"),
        WIN("win.mp3");

        private final String fileName;

        Sound(String fileName) {
            this.fileName = fileName;
        }
    }

    private static final Map<Sound, AudioClip> CLIPS = new EnumMap<>(Sound.class);

    static {
        for (Sound sound : Sound.values()) {
            URL url = SoundManager.class.getResource(FOLDER + sound.fileName);
            if (url == null) {
                System.err.println("[sound] Not found: " + sound.fileName);
                continue;   // to make sure the game will still run even without this sound
            }
            try {
                CLIPS.put(sound, new AudioClip(url.toExternalForm()));
            } catch (Exception e) {
                System.err.println("[sound] Could not load " + sound.fileName + ": " + e);
            }
        }
    }

    public static void play(Sound sound) {
        AudioClip clip = CLIPS.get(sound);
        if (clip != null) {
            clip.play();
        }
    }

    public static void stop(Sound... sounds) {
        for (Sound sound : sounds) {
            AudioClip clip = CLIPS.get(sound);
            if (clip != null) {
                clip.stop();
            }
        }
    }

    public static void addButtonSounds(Button... buttons) {
        for (Button button : buttons) {
            button.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> play(Sound.HOVER));
            button.addEventHandler(ActionEvent.ACTION, e -> play(Sound.CLICK));
        }
    }
}