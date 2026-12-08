package com.example.cmsc23mpranarubinas.controller;

import com.example.cmsc23mpranarubinas.model.GameEngine;
import com.example.cmsc23mpranarubinas.model.Question;
import com.example.cmsc23mpranarubinas.util.VideoBackground;
import java.io.IOException;
import java.util.Arrays;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.media.MediaView;
import javafx.util.Duration;
import com.example.cmsc23mpranarubinas.util.SoundManager;
import com.example.cmsc23mpranarubinas.util.SoundManager.Sound;

//   Controls main game screen including questions, lifelines, and prize ladder
public class GameController {

    private static final String VIEW = "/com/example/cmsc23mpranarubinas/view/";
    private static final String MEDIA = "/com/example/cmsc23mpranarubinas/media/";
    private static final String[] LETTERS = {"A", "B", "C", "D"};

    private static final double CORRECT_DELAY = 1.5;   // seconds the player sees the result
    private static final double WRONG_DELAY = 2.5;

    private final GameEngine engine = new GameEngine();

    @FXML private StackPane root;
    @FXML private MediaView backgroundView;

    @FXML private Button playAgainButton;
    @FXML private Label questionNumberLabel;
    @FXML private Button fiftyFiftyButton;
    @FXML private Button phoneButton;
    @FXML private Button audienceButton;

    @FXML private Label lifelineResultLabel;
    @FXML private Label questionLabel;
    @FXML private Button answerA;
    @FXML private Button answerB;
    @FXML private Button answerC;
    @FXML private Button answerD;

    @FXML private ImageView highlight0, highlight1, highlight2, highlight3, highlight4;
    @FXML private ImageView highlight5, highlight6, highlight7, highlight8, highlight9;
    @FXML private ImageView highlight10, highlight11, highlight12, highlight13, highlight14;

    private Button[] answerButtons;
    private ImageView[] highlights;
    private VideoBackground video;
    private PauseTransition pendingPause;
    private boolean locked = false;

    @FXML
    public void initialize() {
        //   Group UI controls, start background vid, and show first question
        answerButtons = new Button[]{answerA, answerB, answerC, answerD};
        highlights = new ImageView[]{highlight0, highlight1, highlight2, highlight3, highlight4,
                highlight5, highlight6, highlight7, highlight8, highlight9,
                highlight10, highlight11, highlight12, highlight13, highlight14};

        video = new VideoBackground(backgroundView, root);
        video.play(MEDIA + "game_bg.mp4");

        showQuestion();

        SoundManager.addButtonSounds(playAgainButton);
    }

    //   Loads current question and choices, current lifelines available, and the ladder highlight
    private void showQuestion() {
        Question q = engine.getCurrentQuestion();
        questionNumberLabel.setText("Question " + engine.getQuestionNumber()
                + " of " + engine.getTotalQuestions());
        questionLabel.setText(q.getText());

        for (int i = 0; i < answerButtons.length; i++) {
            answerButtons[i].setText(LETTERS[i] + ". " + q.getChoice(i));
            answerButtons[i].setDisable(false);   // undo a previous 50:50
            answerButtons[i].getStyleClass().removeAll("answer-correct", "answer-wrong");
        }
        lifelineResultLabel.setText("");
        locked = false;

        highlightLadder(engine.getCurrentIndex());
        refreshLifelineButtons();
    }

    //   Checks the chosen answer and moves to the next screen or question
    @FXML
    private void onAnswerClicked(ActionEvent event) {
        if (locked) {
            return;
        }
        locked = true;
        SoundManager.stop(Sound.FIFTY_FIFTY, Sound.PHONE, Sound.AUDIENCE);

        int chosen = Arrays.asList(answerButtons).indexOf((Button) event.getSource());
        int correct = engine.getCurrentQuestion().getCorrectIndex();

        if (engine.isCorrect(chosen)) {
            SoundManager.play(Sound.CORRECT);
            answerButtons[chosen].getStyleClass().add("answer-correct");   // text turns blue
            pauseThen(CORRECT_DELAY, this::goToNextQuestion);
        } else {
            SoundManager.play(Sound.WRONG);
            answerButtons[chosen].getStyleClass().add("answer-wrong");   // text turns red if answer is wrong
            answerButtons[correct].getStyleClass().add("answer-correct");   // shows right answer (blue text)
            int prize = engine.getPrizeOnLoss();
            pauseThen(WRONG_DELAY, () -> showEndScreen(false, prize));
        }
    }

    //   Goes to the win screen on the last question, or advances to the next one
    private void goToNextQuestion() {
        if (engine.isLastQuestion()) {
            showEndScreen(true, engine.getPrizeOnWin());
        } else {
            engine.nextQuestion();
            showQuestion();
        }
    }

    //   Waits a short time before running the next game step
    private void pauseThen(double seconds, Runnable action) {
        pendingPause = new PauseTransition(Duration.seconds(seconds));
        pendingPause.setOnFinished(e -> action.run());
        pendingPause.play();
    }

    //   Shows the highlight image for the current question level
    private void highlightLadder(int currentIndex) {
        for (int i = 0; i < highlights.length; i++) {
            highlights[i].setVisible(i == currentIndex);
        }
    }

    //   Enables or disables lifeline buttons based on whether they are used
    private void refreshLifelineButtons() {
        fiftyFiftyButton.setDisable(!engine.isFiftyFiftyAvailable());
        phoneButton.setDisable(!engine.isPhoneAvailable());
        audienceButton.setDisable(!engine.isAudienceAvailable());
    }

    //   Removes two wrong choices for the current question
    @FXML
    private void onFiftyFiftyClicked() {
        if (locked || !engine.isFiftyFiftyAvailable()) {
            return;
        }
        SoundManager.play(Sound.FIFTY_FIFTY);
        for (int i : engine.useFiftyFifty()) {   // to hide two wrong choices
            answerButtons[i].setText("");
            answerButtons[i].setDisable(true);
        }
        refreshLifelineButtons();
    }

    //   Shows a simulated friend suggestion
    @FXML
    private void onPhoneClicked() {
        if (locked || !engine.isPhoneAvailable()) {
            return;
        }
        SoundManager.play(Sound.PHONE);
        int pick = engine.usePhoneAFriend();
        lifelineResultLabel.setText("Your friend thinks the answer is " + LETTERS[pick] + ".");
        refreshLifelineButtons();
    }

    //   Shows simulated audience percentages
    @FXML
    private void onAudienceClicked() {
        if (locked || !engine.isAudienceAvailable()) {
            return;
        }
        SoundManager.play(Sound.AUDIENCE);
        int[] pct = engine.useAskAudience();   // generate 4 percentages that add up to 100
        lifelineResultLabel.setText("A: " + pct[0] + "%    B: " + pct[1] + "%    C: " + pct[2]
                + "%    D: " + pct[3] + "%");
        refreshLifelineButtons();
    }

    //   Restarts the game from Question 1
    @FXML
    private void onPlayAgainClicked() {
        if (pendingPause != null) {
            pendingPause.stop();
        }
        SoundManager.stop(Sound.CORRECT, Sound.WRONG, Sound.FIFTY_FIFTY, Sound.PHONE, Sound.AUDIENCE);
        engine.reset();
        showQuestion();   // re-enables the lifeline buttons
    }

    //   Opens the end screen and stops the game background video
    private void showEndScreen(boolean won, int prize) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(VIEW + "EndView.fxml"));
            Parent endRoot = loader.load();
            EndController end = loader.getController();
            end.setResult(won, prize);

            video.stop();   // stops the video before leaving the screen
            root.getScene().setRoot(endRoot);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
