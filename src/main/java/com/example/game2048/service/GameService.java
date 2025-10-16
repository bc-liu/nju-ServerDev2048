package com.example.game2048.service;

import com.example.game2048.model.GameState;
import org.springframework.stereotype.Service;

@Service
public class GameService {

    public GameState newGame() {
        return new GameState();
    }

    public GameState move(GameState gameState, String direction) {
        if (gameState.isGameOverFlag()) {
            return gameState;
        }

        boolean moved = false;
        switch (direction.toLowerCase()) {
            case "left":
                moved = gameState.moveLeft();
                break;
            case "right":
                moved = gameState.moveRight();
                break;
            case "up":
                moved = gameState.moveUp();
                break;
            case "down":
                moved = gameState.moveDown();
                break;
        }

        if (moved) {
            gameState.addRandomTile();
        }

        gameState.isGameOver();

        return gameState;
    }

    public GameState resetGame() {
        return new GameState();
    }
}
