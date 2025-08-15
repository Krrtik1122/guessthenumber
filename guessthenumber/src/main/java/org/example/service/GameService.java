package com.guessthenumber.service;

import com.guessthenumber.model.GameState;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class GameService {
    private GameState gameState;

    public GameState startNewGame(int maxAttempts) {
        int randomNum = new Random().nextInt(100) + 1;
        gameState = new GameState(randomNum, maxAttempts);
        return gameState;
    }

    public String makeGuess(int guess) {
        if (gameState == null) return "No game started yet!";
        if (gameState.getAttemptsLeft() <= 0) return "No attempts left! Start a new game.";

        gameState.setAttemptsLeft(gameState.getAttemptsLeft() - 1);

        if (guess == gameState.getTargetNumber()) {
            gameState.setScore(gameState.getScore() + (gameState.getAttemptsLeft() + 1) * 10);
            return "Correct! 🎯 The number was " + gameState.getTargetNumber();
        } else if (guess > gameState.getTargetNumber()) {
            return "Too high! Try again.";
        } else {
            return "Too low! Try again.";
        }
    }

    public GameState getScore() {
        return gameState;
    }

    public GameState nextRound(int maxAttempts) {
        int randomNum = new Random().nextInt(100) + 1;
        gameState.setTargetNumber(randomNum);
        gameState.setAttemptsLeft(maxAttempts);
        gameState.setRound(gameState.getRound() + 1);
        return gameState;
    }
}
