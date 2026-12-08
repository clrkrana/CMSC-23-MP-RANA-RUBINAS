package com.example.cmsc23mpranarubinas.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class GameEngine {
    private final List<Question> questions = QuestionBank.createQuestions();
    private int currentIndex = 0;

    // Fields for the Lifelines
    private boolean fiftyFiftyUsed = false;
    private boolean phoneUsed = false;
    private boolean audienceUsed = false;
    private final Random random = new Random();
    private final List<Integer> hiddenChoices = new ArrayList<>();   // Choices hidden by 50:50 on the CURRENT question

    // Checking whether Lifelines are available or already used
    public boolean isFiftyFiftyAvailable() {
        return !fiftyFiftyUsed;
    }
    public boolean isPhoneAvailable() {
        return !phoneUsed;
    }
    public boolean isAudienceAvailable() {
        return !audienceUsed;
    }

    // Logic for 50:50 Lifeline
    public List<Integer> useFiftyFifty() {
        List<Integer> toHide = new ArrayList<>();
        if (fiftyFiftyUsed) {
            return toHide;  // If the 50:50 lifeline is already used, nothing will be hidden
        }
        fiftyFiftyUsed = true;

        int correct = getCurrentQuestion().getCorrectIndex();
        List<Integer> wrongChoices = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            if (i != correct) {
                wrongChoices.add(i);   // Collect the 3 wrong answers
            }
        }
        Collections.shuffle(wrongChoices, random);   // Mixes the 3 wrong answers
        toHide.add(wrongChoices.get(0));   // Hide any two of the 3 wrong answers
        toHide.add(wrongChoices.get(1));
        hiddenChoices.addAll(toHide);   // Remember them, so Phone and Audience will not point to a hidden choice
        return toHide;
    }

    // Logic for Phone a Friend
    public int usePhoneAFriend() {
        if (phoneUsed) {
            return -1;   // If the Phone a Friend is already used, there will be no suggestion
        }
        phoneUsed = true;

        int correct = getCurrentQuestion().getCorrectIndex();

        int chance;
        if (currentIndex < 5) {   // If the current question is 1 - 5 (index 0 - 4), the chance of a friend to get the right answer is 90%
            chance = 90;
        } else if (currentIndex < 10) {   // If the current question is 6 - 10 (index 5 - 9), the chance of a friend to get the right answer is 70%
            chance = 70;
        } else {
            chance = 50;   // If the current question is 11 - 15 (index 10 - 14), the chance of a friend to get the right answer is 50%
        }

        if (random.nextInt(100) < chance) {  // Gives a random number from 0 - 99. If the random number falls below "chance", then the friend is right.
            return correct; // Friend is right
        }

        List<Integer> visibleWrong = new ArrayList<>();   // Friend is wrong. Pick a wrong choice that is still visible.
        for (int i = 0; i < 4; i++) {
            if (i != correct && !hiddenChoices.contains(i)) {
                visibleWrong.add(i);
            }
        }
        return visibleWrong.get(random.nextInt(visibleWrong.size()));
    }

    // Logic for Audience
    public int [] useAskAudience() {
        if (audienceUsed) {
            return new int[4];   // If Audience is already used, all percentage will be zero
        }
        audienceUsed = true;

        int correct = getCurrentQuestion().getCorrectIndex();

        int minShare;
        int maxShare;
        if (currentIndex < 5) {   // If the current question is 1 - 5 (index 0 - 4), the percentage for the correct answer is 60% - 85%
            minShare = 60;
            maxShare = 85;
        } else if (currentIndex < 10) {   // If the current question is 6 - 10 (index 5 - 9), the percentage for the correct answer is 40% - 65%
            minShare = 40;
            maxShare = 65;
        } else {   // If the current question is 11 - 15 (index 10 - 14), the percentage for the correct answer is 25% - 50%
            minShare = 25;
            maxShare = 50;
        }

        int correctShare = minShare + random.nextInt(maxShare - minShare + 1);
        int remaining = 100 - correctShare;   // Percentage left for the three wrong answers

        List<Integer> wrongChoices = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            if (i != correct && !hiddenChoices.contains(i)) {   // Hidden choices get 0%
                wrongChoices.add(i);
            }
        }
        Collections.shuffle(wrongChoices, random);   // Shuffles so the wrong choice that gets the biggest percentage share is not the same everytime

        int [] result = new int [4];
        result[correct] = correctShare;
        for (int k = 0; k < wrongChoices.size(); k++) {
            int share;
            if (k == wrongChoices.size() - 1) {
                share = remaining;   // The last visible wrong choice gets whatever is left, so the total is always exactly 100.
            } else {
                share = random.nextInt(remaining + 1);   // Gives this wrong choice a random share of what is left (0 up to all of it).
            }
            result[wrongChoices.get(k)] = share;
            remaining -= share;
        }
        return result;
    }

    // For Play Again
    public void reset() {
        currentIndex = 0;   // Back to Question 1
        fiftyFiftyUsed = false;   // 50:50 us available again
        phoneUsed = false;   // Phone a Friend is available again
        audienceUsed = false;   // Ask the Audience is available again
        hiddenChoices.clear();   // Nothing is hidden anymore
    }


    public Question getCurrentQuestion() {
        return questions.get(currentIndex);
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int getQuestionNumber() {
        return currentIndex + 1;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public boolean isLastQuestion() {
        return currentIndex == questions.size() - 1;
    }

    public boolean isCorrect(int chosenIndex) {
        return chosenIndex == getCurrentQuestion().getCorrectIndex();
    }

    public void nextQuestion() {
        if (!isLastQuestion()) {
            currentIndex++;
            hiddenChoices.clear();   // 50:50 only affects the question it was used on
        }
    }

    public int getPrizeOnLoss() {
        return PrizeLadder.getSafePrize(currentIndex);
    }

    public int getPrizeOnWin() {
        return PrizeLadder.getPrize(questions.size() - 1);
    }

}

