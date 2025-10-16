package com.example.game2048.model;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private int[][] board;
    private int score;
    private boolean gameOver;
    private boolean won;
    private int size = 4;

    public GameState() {
        this.board = new int[size][size];
        this.score = 0;
        this.gameOver = false;
        this.won = false;
        initializeBoard();
    }

    public GameState(int[][] board, int score, boolean gameOver, boolean won) {
        this.board = new int[size][size];
        for (int i = 0; i < size; i++) {
            System.arraycopy(board[i], 0, this.board[i], 0, size);
        }
        this.score = score;
        this.gameOver = gameOver;
        this.won = won;
    }

    private void initializeBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = 0;
            }
        }
        addRandomTile();
        addRandomTile();
    }

    public void addRandomTile() {
        List<int[]> emptyCells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 0) {
                    emptyCells.add(new int[] { i, j });
                }
            }
        }

        if (!emptyCells.isEmpty()) {
            int[] randomCell = emptyCells.get((int) (Math.random() * emptyCells.size()));
            board[randomCell[0]][randomCell[1]] = Math.random() < 0.9 ? 2 : 4;
        }
    }

    public boolean moveLeft() {
        boolean moved = false;
        for (int i = 0; i < size; i++) {
            int[] row = new int[size];
            int writeIndex = 0;

            for (int j = 0; j < size; j++) {
                if (board[i][j] != 0) {
                    row[writeIndex++] = board[i][j];
                }
            }

            for (int j = 0; j < size; j++) {
                if (board[i][j] != row[j]) {
                    moved = true;
                }
                board[i][j] = row[j];
            }

            for (int j = 0; j < size - 1; j++) {
                if (board[i][j] != 0 && board[i][j] == board[i][j + 1]) {
                    board[i][j] *= 2;
                    score += board[i][j];
                    if (board[i][j] == 2048) {
                        won = true;
                    }
                    for (int k = j + 1; k < size - 1; k++) {
                        board[i][k] = board[i][k + 1];
                    }
                    board[i][size - 1] = 0;
                    moved = true;
                }
            }
        }
        return moved;
    }

    public boolean moveRight() {
        boolean moved = false;
        for (int i = 0; i < size; i++) {
            int[] row = new int[size];
            int writeIndex = size - 1;

            for (int j = size - 1; j >= 0; j--) {
                if (board[i][j] != 0) {
                    row[writeIndex--] = board[i][j];
                }
            }

            for (int j = 0; j < size; j++) {
                if (board[i][j] != row[j]) {
                    moved = true;
                }
                board[i][j] = row[j];
            }

            for (int j = size - 1; j > 0; j--) {
                if (board[i][j] != 0 && board[i][j] == board[i][j - 1]) {
                    board[i][j] *= 2;
                    score += board[i][j];
                    if (board[i][j] == 2048) {
                        won = true;
                    }
                    for (int k = j - 1; k > 0; k--) {
                        board[i][k] = board[i][k - 1];
                    }
                    board[i][0] = 0;
                    moved = true;
                }
            }
        }
        return moved;
    }

    public boolean moveUp() {
        boolean moved = false;
        for (int j = 0; j < size; j++) {
            int[] col = new int[size];
            int writeIndex = 0;

            for (int i = 0; i < size; i++) {
                if (board[i][j] != 0) {
                    col[writeIndex++] = board[i][j];
                }
            }

            for (int i = 0; i < size; i++) {
                if (board[i][j] != col[i]) {
                    moved = true;
                }
                board[i][j] = col[i];
            }

            for (int i = 0; i < size - 1; i++) {
                if (board[i][j] != 0 && board[i][j] == board[i + 1][j]) {
                    board[i][j] *= 2;
                    score += board[i][j];
                    if (board[i][j] == 2048) {
                        won = true;
                    }
                    for (int k = i + 1; k < size - 1; k++) {
                        board[k][j] = board[k + 1][j];
                    }
                    board[size - 1][j] = 0;
                    moved = true;
                }
            }
        }
        return moved;
    }

    public boolean moveDown() {
        boolean moved = false;
        for (int j = 0; j < size; j++) {
            int[] col = new int[size];
            int writeIndex = size - 1;

            for (int i = size - 1; i >= 0; i--) {
                if (board[i][j] != 0) {
                    col[writeIndex--] = board[i][j];
                }
            }

            for (int i = 0; i < size; i++) {
                if (board[i][j] != col[i]) {
                    moved = true;
                }
                board[i][j] = col[i];
            }

            for (int i = size - 1; i > 0; i--) {
                if (board[i][j] != 0 && board[i][j] == board[i - 1][j]) {
                    board[i][j] *= 2;
                    score += board[i][j];
                    if (board[i][j] == 2048) {
                        won = true;
                    }
                    for (int k = i - 1; k > 0; k--) {
                        board[k][j] = board[k - 1][j];
                    }
                    board[0][j] = 0;
                    moved = true;
                }
            }
        }
        return moved;
    }

    public boolean isGameOver() {
        if (gameOver)
            return true;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 0) {
                    return false;
                }
            }
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if ((i < size - 1 && board[i][j] == board[i + 1][j]) ||
                        (j < size - 1 && board[i][j] == board[i][j + 1])) {
                    return false;
                }
            }
        }

        gameOver = true;
        return true;
    }

    // Getters and Setters
    public int[][] getBoard() {
        return board;
    }

    public void setBoard(int[][] board) {
        this.board = board;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isGameOverFlag() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public boolean isWon() {
        return won;
    }

    public void setWon(boolean won) {
        this.won = won;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
