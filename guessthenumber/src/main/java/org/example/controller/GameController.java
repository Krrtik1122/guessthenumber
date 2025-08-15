package com.guessthenumber.controller;

import com.guessthenumber.model.GameState;
import com.guessthenumber.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/game")
@CrossOrigin(origins = "*") // Allow frontend to connect
public class GameController {

    @Autowired
    private GameService gameService;

    @PostMapping("/start")
    public GameState startGame(@RequestParam(defaultValue = "5") int maxAttempts) {
        return gameService.startNewGame(maxAttempts);
    }

    @PostMapping("/guess")
    public String guess(@RequestParam int number) {
        return gameService.makeGuess(number);
    }

    @GetMapping("/score")
    public GameState score() {
        return gameService.getScore();
    }

    @PostMapping("/next-round")
    public GameState nextRound(@RequestParam(defaultValue = "5") int maxAttempts) {
        return gameService.nextRound(maxAttempts);
    }
}
