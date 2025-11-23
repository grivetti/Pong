package com.learn.pong;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Shape2D;

public interface EntityInterface {

    public float getX();

    public float getWidth();
    public float getY();
    public float getHeight();

    public float getXSpeed();
    public float getYSpeed();

    public Shape2D getBounds();

    public Color getColor();
}
