package com.learn.pong;

public interface ConfigInterface {
    int[][] getControllers();
    int[] getDifficulty();         // {speed, size}
    int getBallQuantity();

    Configuration.DifficultEnum getDifficultyType();
    Configuration.BallEnum getBallType();
    Configuration.ControllerEnum getControllerP1();
    Configuration.ControllerEnum getControllerP2();
}
