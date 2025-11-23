package com.learn.pong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import java.util.ArrayList;
import java.util.Random;

public class Pong {

    // Camera and Viewport
    private OrthographicCamera camera;
    private Viewport viewport;

    // Rendering
    private ShapeRenderer shape;
    private SpriteBatch batch;
    private BitmapFont font;


    // Game objects
    private Paddle[] players;
    private ArrayList<Ball> balls;

    private Configuration configuration;

    public Pong(OrthographicCamera camera, FitViewport viewport, Configuration configuration) {
        // Camera & Viewport
        this.camera = camera;
        this.viewport = viewport;

        // Renderers
        shape = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.setColor(Color.WHITE);

        // Game mode settings
        this.configuration = configuration;

        // Paddles using world coordinates, not screen pixels
        players = new Paddle[]{
            new Paddle(40,                // x
                MenuScreen.WORLD_HEIGHT / 2 - 50, // y
                20, 100,
                250, configuration.getControllers()[0]),
            new Paddle(MenuScreen.WORLD_WIDTH - 60,
                MenuScreen.WORLD_HEIGHT / 2 - 50,
                20, 100,
                250, configuration.getControllers()[1])
        };

        // Balls
        Random r = new Random();
        balls = new ArrayList<>();
        for (int i = 0; i < configuration.getBallQuantity(); i++) {
            balls.add(new Ball(
                r.nextFloat() * MenuScreen.WORLD_WIDTH,
                r.nextFloat() * MenuScreen.WORLD_HEIGHT,
                configuration.getDifficulty()[1],
                configuration.getDifficulty()[0]
            ));
        }
    }

    public void update(float delta) {
        // Update balls
        for (Ball ball : balls) {
            ball.update(delta);
            ball.checkPaddle(players[0], players[1]);
            int scorer = ball.checkPoint();
            if (scorer > -1 && scorer < players.length) {
                players[scorer].incPoints();

            }
        }

        // Update paddles
        players[0].update(balls.get(0), delta);
        players[1].update(balls.get(0), delta);
    }

    public void draw() {
        // Clear screen
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Apply viewport
        viewport.apply();
        shape.setProjectionMatrix(camera.combined);
        batch.setProjectionMatrix(camera.combined);

        // Draw text
        batch.begin();
        font.draw(batch, String.valueOf(players[0].getPoints()),
            MenuScreen.WORLD_WIDTH / 2 - 80, MenuScreen.WORLD_HEIGHT - 20);
        font.draw(batch, String.valueOf(players[1].getPoints()),
            MenuScreen.WORLD_WIDTH / 2 + 40, MenuScreen.WORLD_HEIGHT - 20);
        batch.end();

        // Draw shapes
        shape.begin(ShapeRenderer.ShapeType.Filled);

        for (Ball ball : balls) {
            ball.draw(shape);
        }

        players[0].draw(shape);
        players[1].draw(shape);

        shape.end();
    }

    public void resize(int width, int height) {
    }

    public void dispose() {
        shape.dispose();
        batch.dispose();
        font.dispose();
    }
}
