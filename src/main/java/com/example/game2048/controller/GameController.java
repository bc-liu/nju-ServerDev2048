package com.example.game2048.controller;

import com.example.game2048.model.GameState;
import com.example.game2048.model.User;
import com.example.game2048.service.GameService;
import com.example.game2048.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class GameController {

    @Autowired
    private GameService gameService;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        GameState gameState = (GameState) session.getAttribute("gameState");
        if (gameState == null) {
            gameState = gameService.newGame();
            session.setAttribute("gameState", gameState);
        }

        model.addAttribute("user", user);
        model.addAttribute("gameState", gameState);
        return "game";
    }

    @PostMapping("/move")
    @ResponseBody
    public GameState move(@RequestParam String direction, HttpSession session) {
        GameState gameState = (GameState) session.getAttribute("gameState");
        if (gameState == null) {
            gameState = gameService.newGame();
        }

        gameState = gameService.move(gameState, direction);
        session.setAttribute("gameState", gameState);

        // 更新用户最高分
        User user = (User) session.getAttribute("user");
        if (user != null) {
            userService.updateBestScore(user, gameState.getScore());
            session.setAttribute("user", user);
        }

        return gameState;
    }

    @PostMapping("/newgame")
    @ResponseBody
    public GameState newGame(HttpSession session) {
        GameState gameState = gameService.newGame();
        session.setAttribute("gameState", gameState);
        return gameState;
    }
}
