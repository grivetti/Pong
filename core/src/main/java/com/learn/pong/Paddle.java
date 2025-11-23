package com.learn.pong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Shape2D;

public class Paddle implements EntityInterface {

    // Position and dimensions
    private float x;
    private float y;
    private float width;
    private float height;

    // Motion
    private float ySpeed;

    // Control
    private int[] controller;    // [UP, DOWN]

    // Scoring
    private int points;

    // Collision object
    private Rectangle bounds;

    private Color color = Color.WHITE;

    public Paddle(float x, float y, float width, float height,
                  float ySpeed, int[] controller) {

        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        this.ySpeed = ySpeed;
        this.controller = controller;

        this.points = 0;

        this.bounds = new Rectangle(x, y, width, height);
    }

    // ---------------------------------------------------------------------
    // GET
    // ---------------------------------------------------------------------

    public int[] getController() {
        return  controller;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public float getX() {
        return x;
    }

    public float getWidth() {
        return width;
    }

    @Override
    public float getY() {
        return y;
    }

    public float getHeight() {
        return height;
    }

    @Override
    public float getXSpeed() {
        return 0;
    }

    @Override
    public float getYSpeed() {
        return ySpeed;
    }

    @Override
    public Shape2D getBounds(){
        return bounds;
    }

    @Override
    public Color getColor(){
        return color;
    }

    // ---------------------------------------------------------------------
    // UPDATE
    // ---------------------------------------------------------------------
    public void update(Ball targetBall, float delta) {

        boolean upPressed = Gdx.input.isKeyPressed(controller[0]);
        boolean downPressed = Gdx.input.isKeyPressed(controller[1]);

        if (upPressed) {
            y += ySpeed * delta;
        }
        if (downPressed) {
            y -= ySpeed * delta;
        }

        // Clamp paddle inside world
        if (y < 0) y = 0;
        if (y + height > MenuScreen.WORLD_HEIGHT) y = MenuScreen.WORLD_HEIGHT - height;

        // Update hitbox
        bounds.setPosition(x, y);
    }

    public int incPoints(){
        points++;
        return points;
    }

    // ---------------------------------------------------------------------
    // DRAW
    // ---------------------------------------------------------------------
    public void draw(ShapeRenderer shape) {
        shape.setColor(color);
        shape.rect(x, y, width, height);
    }
}
