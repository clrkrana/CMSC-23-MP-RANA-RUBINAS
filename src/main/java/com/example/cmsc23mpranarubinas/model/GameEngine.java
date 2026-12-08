package com.example.cmsc23mpranarubinas.model;

import java.util.List;

public class GameEngine {
    private final List<Question> questions = QuestionBank.createQuestions();
    private int currentIndex = 0;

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
        }
    }

    public int getPrizeOnLoss() {
        return PrizeLadder.getSafePrize(currentIndex);
    }

    public int getPrizeOnWin() {
        return PrizeLadder.getPrize(questions.size() - 1);
    }

}

