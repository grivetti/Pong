package com.learn.pong;

import com.badlogic.gdx.Input;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Configuration implements ConfigInterface {

    public enum DifficultEnum {
        EASY("Easy"), MEDIUM("Medium"), HARD("Hard");
        public final String value;
        DifficultEnum(String value){ this.value = value; }
    }

    public enum BallEnum {
        NORMAL("Normal"), DOUBLE("Double"), CRAZY("Crazy");
        public final String value;
        BallEnum(String value){ this.value = value; }
    }

    public enum ControllerEnum {
        WASD("WASD"), ARROW_KEYS("Arrows Key");
        public final String value;
        ControllerEnum(String value){ this.value = value; }
    }

    private final Map<String, int[]> controllerConfig = new HashMap<>();
    private final Map<String, int[]> difficultyConfig = new HashMap<>();
    private final Map<String, Integer> ballConfig = new HashMap<>();

    private final int[][] controllers;
    private final int[] difficulty;
    private final int ball_qtd;

    // Store original selections for the menu UI
    private final BallEnum ballType;
    private final DifficultEnum diffType;
    private final ControllerEnum controller0Type;
    private final ControllerEnum controller1Type;

    public Configuration(BallEnum balls,
                     DifficultEnum difficult,
                     ControllerEnum controller0,
                     ControllerEnum controller1)
    {
        this.ballType = balls;
        this.diffType = difficult;
        this.controller0Type = controller0;
        this.controller1Type = controller1;

        // Controller mappings
        controllerConfig.put("WASD",       new int[]{Input.Keys.W, Input.Keys.S});
        controllerConfig.put("Arrows Key", new int[]{Input.Keys.UP, Input.Keys.DOWN});

        this.controllers = new int[][]{
            controllerConfig.get(controller0.value),
            controllerConfig.get(controller1.value)
        };

        // Difficulty mappings: speed, size
        difficultyConfig.put("Easy",   new int[]{150,15});
        difficultyConfig.put("Medium", new int[]{250,10});
        difficultyConfig.put("Hard",   new int[]{350,5});

        this.difficulty = difficultyConfig.get(difficult.value);

        // Ball quantity mappings
        Random r = new Random();
        ballConfig.put("Normal", 1);
        ballConfig.put("Double", 2);
        ballConfig.put("Crazy", r.nextInt(2, 8 + 1));

        this.ball_qtd = ballConfig.get(balls.value);
    }

    // Interface Implementation
    @Override
    public int[][] getControllers() { return controllers; }

    @Override
    public int[] getDifficulty() { return difficulty; }

    @Override
    public int getBallQuantity() { return ball_qtd; }

    @Override
    public Configuration.DifficultEnum getDifficultyType() { return diffType; }

    @Override
    public Configuration.BallEnum getBallType() { return ballType; }

    @Override
    public Configuration.ControllerEnum getControllerP1() { return controller0Type; }

    @Override
    public Configuration.ControllerEnum getControllerP2() { return controller1Type; }
}
