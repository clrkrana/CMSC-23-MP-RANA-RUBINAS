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

/**
 * Controller for GameView.fxml (frontend side).
 * It only DISPLAYS the game: every rule (is it correct? what is the prize? what do the
 * lifelines return?) comes from GameEngine.
 */
public class GameController {

    private static final String VIEW = "/com/example/cmsc23mpranarubinas/view/";
    private static final String MEDIA = "/com/example/cmsc23mpranarubinas/media/";
    private static final String[] LETTERS = {"A", "B", "C", "D"};

    private static final double CORRECT_DELAY = 1.5;   // seconds the player sees the result
    private static final double WRONG_DELAY = 2.5;

    // ---------- Model (owned by partner) ----------
    private final GameEngine engine = new GameEngine();

    // ---------- fx:ids from GameView.fxml (owned by frontend) ----------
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

    // highlightN = ladder level index N (highlight0 = Q1 ... highlight14 = Q15)
    @FXML private ImageView highlight0, highlight1, highlight2, highlight3, highlight4;
    @FXML private ImageView highlight5, highlight6, highlight7, highlight8, highlight9;
    @FXML private ImageView highlight10, highlight11, highlight12, highlight13, highlight14;

    // ---------- UI state ----------
    private Button[] answerButtons;       // index 0..3 = A..D, same as the engine's choice indexes
    private ImageView[] highlights;       // index 0..14 = ladder level
    private VideoBackground video;
    private PauseTransition pendingPause; // the "wait, then move on" timer
    private boolean locked = false;       // true while the answer result is being shown

    @FXML
    public void initialize() {
        answerButtons = new Button[]{answerA, answerB, answerC, answerD};
        highlights = new ImageView[]{highlight0, highlight1, highlight2, highlight3, highlight4,
                highlight5, highlight6, highlight7, highlight8, highlight9,
                highlight10, highlight11, highlight12, highlight13, highlight14};

        video = new VideoBackground(backgroundView, root);
        video.play(MEDIA + "game_bg.mp4");

        showQuestion();
    }

    // =====================================================================
    // STEP 6 - Show the current question
    // =====================================================================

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

        highlightLadder(engine.getCurrentIndex());   // step 8
        refreshLifelineButtons();                    // step 9
    }

    // =====================================================================
    // STEP 7 - Check the answer, color feedback, move on
    // =====================================================================

    @FXML
    private void onAnswerClicked(ActionEvent event) {
        if (locked) {
            return;   // ignore clicks while the result is showing
        }
        locked = true;

        int chosen = Arrays.asList(answerButtons).indexOf((Button) event.getSource());
        int correct = engine.getCurrentQuestion().getCorrectIndex();

        if (engine.isCorrect(chosen)) {
            answerButtons[chosen].getStyleClass().add("answer-correct");   // text turns blue
            pauseThen(CORRECT_DELAY, this::goToNextQuestion);
        } else {
            answerButtons[chosen].getStyleClass().add("answer-wrong");     // text turns red
            answerButtons[correct].getStyleClass().add("answer-correct");  // and show the right one
            int prize = engine.getPrizeOnLoss();                           // read BEFORE anything changes
            pauseThen(WRONG_DELAY, () -> showEndScreen(false, prize));
        }
    }

    private void goToNextQuestion() {
        if (engine.isLastQuestion()) {
            showEndScreen(true, engine.getPrizeOnWin());
        } else {
            engine.nextQuestion();
            showQuestion();
        }
    }

    /** Waits a moment (so the player can see the colors), then runs the action. */
    private void pauseThen(double seconds, Runnable action) {
        pendingPause = new PauseTransition(Duration.seconds(seconds));
        pendingPause.setOnFinished(e -> action.run());
        pendingPause.play();
    }

    // =====================================================================
    // STEP 8 - Prize ladder highlighting
    // =====================================================================

    /** All 15 overlays are the same size and stacked, so we only choose which one is visible. */
    private void highlightLadder(int currentIndex) {
        for (int i = 0; i < highlights.length; i++) {
            highlights[i].setVisible(i == currentIndex);
        }
    }

    // =====================================================================
    // STEP 9 - Lifelines
    // =====================================================================

    /** The engine knows which lifelines are used; the buttons just copy that. */
    private void refreshLifelineButtons() {
        fiftyFiftyButton.setDisable(!engine.isFiftyFiftyAvailable());
        phoneButton.setDisable(!engine.isPhoneAvailable());
        audienceButton.setDisable(!engine.isAudienceAvailable());
    }

    @FXML
    private void onFiftyFiftyClicked() {
        if (locked || !engine.isFiftyFiftyAvailable()) {
            return;
        }
        for (int i : engine.useFiftyFifty()) {   // the two wrong choices to hide
            answerButtons[i].setText("");
            answerButtons[i].setDisable(true);
        }
        refreshLifelineButtons();
    }

    @FXML
    private void onPhoneClicked() {
        if (locked || !engine.isPhoneAvailable()) {
            return;
        }
        int pick = engine.usePhoneAFriend();
        lifelineResultLabel.setText("Your friend thinks the answer is " + LETTERS[pick] + ".");
        refreshLifelineButtons();
    }

    @FXML
    private void onAudienceClicked() {
        if (locked || !engine.isAudienceAvailable()) {
            return;
        }
        int[] pct = engine.useAskAudience();   // 4 percentages that add up to 100
        lifelineResultLabel.setText("A: " + pct[0] + "%    B: " + pct[1] + "%    C: " + pct[2]
                + "%    D: " + pct[3] + "%");
        refreshLifelineButtons();
    }

    // =====================================================================
    // STEP 10 - End screen and Play Again
    // =====================================================================

    @FXML
    private void onPlayAgainClicked() {
        if (pendingPause != null) {
            pendingPause.stop();   // cancel a move-on that was waiting
        }
        engine.reset();
        showQuestion();            // also re-enables the lifeline buttons
    }

    /** Loads EndView.fxml, tells it the result, and swaps it in. */
    private void showEndScreen(boolean won, int prize) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(VIEW + "EndView.fxml"));
            Parent endRoot = loader.load();
            EndController end = loader.getController();
            end.setResult(won, prize);

            video.stop();   // release the video before leaving this screen
            root.getScene().setRoot(endRoot);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
