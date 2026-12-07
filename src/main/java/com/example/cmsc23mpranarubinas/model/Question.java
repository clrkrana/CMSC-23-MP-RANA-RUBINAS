// Stage 3A: Question Class
// Goal:

package com.example.cmsc23mpranarubinas.model;

// Fields (Data every question stores)
public class Question {
    private final String text;
    private final String[] choices;
    private final int correctIndex;

// Constructors
    public Question (String text, String a, String b, String c, String d, int correctIndex) {
        this.text = text;
        this.choices = new String[]{a, b, c, d};
        this.correctIndex = correctIndex;
    }

// Getters (For the private fields)
    public String getText() {
        return text;
    }

    public String getChoice(int index){
        return choices[index];
    }

    public int getCorrectIndex() {
        return correctIndex;
    }
}
