package com.learn.pong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class MenuScreen implements Screen {
    private Main main;

    // Camera and Viewport
    private OrthographicCamera camera;
    private FitViewport viewport;
    private Configuration configuration;

    // Logical Resolution (Virtual Resolution)
    public static final float WORLD_WIDTH = 800;
    public static final float WORLD_HEIGHT = 600;

    private Stage stage;

    MenuScreen(Main main){
        this.main = main;
    }

    @Override
    public void show() {
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        stage = new Stage(viewport);

        configuration = new Configuration(Configuration.BallEnum.NORMAL,Configuration.DifficultEnum.MEDIUM,Configuration.ControllerEnum.WASD, Configuration.ControllerEnum.ARROW_KEYS);

        viewport.apply();
        Gdx.input.setInputProcessor(stage);

        Skin skin = new Skin(Gdx.files.internal("ui/plain-james-ui.json"));


        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        Label title = new Label("Pong", skin);
        title.setFontScale(2f);


        TextButton playButton = new TextButton("Play", skin);
        TextButton configurationButton = new TextButton("Configuration", skin);
        TextButton exitButton = new TextButton("Exit", skin);

        // Add buttons to table (layout)
        table.add(title).padBottom(40).row();
        table.add(playButton).pad(10).row();
        table.add(configurationButton).pad(10).row();
        table.add(exitButton).pad(10).row();
        // Button listeners
        playButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                main.setScreen(new GameScreen(main, camera, viewport, configuration));
            }
        });

        configurationButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                main.setScreen(new ConfigurationScreen(main, camera, viewport, configuration));
            }
        });

        exitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.DARK_GRAY);

        stage.act(delta);
        stage.draw();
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
    }
}
