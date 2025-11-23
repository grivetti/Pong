package com.learn.pong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class GameScreen implements Screen{
    private OrthographicCamera camera;
    private Viewport viewport;


    Main main;
    Pong game;

    public GameScreen(Main main, OrthographicCamera camera, FitViewport viewport, Configuration configuration){
        this.viewport = viewport;
        this.camera = camera;
        this.main = main;
        game = new Pong(camera, viewport, configuration);

    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        game.update(delta);
        game.draw();

    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        game.dispose();

    }
}
