package com.learn.pong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Shape2D;

public class Ball implements EntityInterface{

    Sound hitSound;
    // Position
    private float x;
    private float y;

    // Movement
    private float xSpeed;
    private float ySpeed;

    // Size
    private final float radius;

    // Collision object
    private final Circle bounds;

    // Appearance
    private Color color = Color.WHITE;

    // World references (constant logical world size)
    public static final float WORLD_WIDTH = MenuScreen.WORLD_WIDTH;
    public static final float WORLD_HEIGHT = MenuScreen.WORLD_HEIGHT;

    public Ball(float x, float y, float radius, float speed) {
        this.x = x;
        this.y = y;

        this.radius = radius;

        this.xSpeed = speed;
        this.ySpeed = speed;

        this.bounds = new Circle(x, y, radius);
        this.hitSound = Gdx.audio.newSound(Gdx.files.internal("hit_sfx.mp3"));
    }

    // ---------------------------------------------------------------------
    // GET
    // ---------------------------------------------------------------------

    public float getX() {
        return x;
    }

    @Override
    public float getWidth() {
        return 0;
    }

    public float getY() {
        return y;
    }

    @Override
    public float getHeight() {
        return 0;
    }

    public float getRadius() {
        return radius;
    }

    public float getXSpeed() {
        return xSpeed;
    }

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
    public void update(float delta) {
        // Move ball
        x += xSpeed * delta;
        y += ySpeed * delta;

        // Bounce off top and bottom
        if (y - radius < 0) {
            y = radius;
            ySpeed = -ySpeed;
            hitSound.play();
        }

        if (y + radius > WORLD_HEIGHT) {
            y = WORLD_HEIGHT - radius;
            ySpeed = -ySpeed;
            hitSound.play();
        }

        // Bounce off left and right (visual only)
        if (x - radius < 0) {
            x = radius;
            xSpeed = -xSpeed;
            hitSound.play();
        }
        if (x + radius > WORLD_WIDTH) {
            x = WORLD_WIDTH - radius;
            xSpeed = -xSpeed;
            hitSound.play();
        }

        // Update collision circle
        bounds.setPosition(x, y);
    }

    /** Returns:
     *   0 → Player 0 scores
     *   1 → Player 1 scores
     *  -1 → No point
     */
    public int checkPoint() {
        if (x - radius <= 0) {
            return 1;  // Right player scores
        }
        if (x + radius >= WORLD_WIDTH) {
            return 0;  // Left player scores
        }
        return -1;
    }

    public void checkPaddle(Paddle p1, Paddle p2) {

        // Left paddle
        if (Intersector.overlaps(bounds, (Rectangle) p1.getBounds())) {
            xSpeed = Math.abs(xSpeed); // ensure moving right
            x = p1.getX() + p1.getWidth() + radius; // place outside paddle
            bounds.setPosition(x, y);
            hitSound.play();
        }

        // Right paddle
        else if (Intersector.overlaps(bounds, (Rectangle) p2.getBounds())) {
            xSpeed = -Math.abs(xSpeed); // ensure moving left
            x = p2.getX() - radius; // place outside paddle
            bounds.setPosition(x, y);
            hitSound.play();
        }
    }

    // ---------------------------------------------------------------------
    // DRAW
    // ---------------------------------------------------------------------
    public void draw(ShapeRenderer shape) {
        shape.setColor(color);
        shape.circle(x, y, radius);
    }
}
