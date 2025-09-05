package com.in28minutes.learn_spring_framework;

import com.in28minutes.learn_spring_framework.game.GameRunner;
import com.in28minutes.learn_spring_framework.game.PacmanGame;

public class App01GamingBasicJava {
    public static void main(String[] args) {
        // var game = new MarioGame();
        var game = new PacmanGame();
        var gameRunner = new GameRunner(game);
        // Game is a dependency
        // Injecting a depedency//or wired into the GameRunner class
        gameRunner.run();
    }
}
