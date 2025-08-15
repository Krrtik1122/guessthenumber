package com.guessthenumber.model;

public class GameState {
    private int targetNumber;
    private int attemptsLeft;
    private int score;
    private int round;

    public GameState(int targetNumber, int attemptsLeft) {
        this.targetNumber = targetNumber;
        this.attemptsLeft = attemptsLeft;
        this.score = 0;
        this.round = 1;
    }

    // Getters & setters
    public int getTargetNumber() { return targetNumber; }
    public void setTargetNumber(int targetNumber) { this.targetNumber = targetNumber; }
    public int getAttemptsLeft() { return attemptsLeft; }
    public void setAttemptsLeft(int attemptsLeft) { this.attemptsLeft = attemptsLeft; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public int getRound() { return round; }
    public void setRound(int round) { this.round = round; }
}
