package com.learn.pong;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class ConfigurationScreen implements Screen {
    private OrthographicCamera camera;
    private FitViewport viewport;
    private Configuration configuration;

    private final Main main;

    private Stage stage;
    private Skin skin;

    private SelectBox<Configuration.DifficultEnum> difficultyBox;
    private SelectBox<Configuration.BallEnum> ballBox;
    private SelectBox<Configuration.ControllerEnum> controllerP1Box;
    private SelectBox<Configuration.ControllerEnum> controllerP2Box;

    public ConfigurationScreen(Main main, OrthographicCamera camera, FitViewport viewport, Configuration configuration) {
        this.camera = camera;
        this.viewport = viewport;
        this.main = main;
        this.configuration = configuration;
    }

    @Override
    public void show() {
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        // Use default skin or your own
        skin = new Skin(Gdx.files.internal("ui/plain-james-ui.json"));

        Table table = new Table();
        table.setFillParent(true);
        table.pad(40);
        stage.addActor(table);

        // Title
        Label title = new Label("Pong Configuration", skin, "default");
        title.setFontScale(2);

        // Select boxes
        difficultyBox = new SelectBox<>(skin);
        difficultyBox.setItems(Configuration.DifficultEnum.values());
        difficultyBox.setSelected(configuration.getDifficultyType());

        ballBox = new SelectBox<>(skin);
        ballBox.setItems(Configuration.BallEnum.values());
        ballBox.setSelected(configuration.getBallType());

        controllerP1Box = new SelectBox<>(skin);
        controllerP1Box.setItems(Configuration.ControllerEnum.values());
        controllerP1Box.setSelected(configuration.getControllerP1());

        controllerP2Box = new SelectBox<>(skin);
        controllerP2Box.setItems(Configuration.ControllerEnum.values());
        controllerP2Box.setSelected(configuration.getControllerP2());

        // Prevent both paddles using the same controller if you want
        controllerP1Box.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                if (controllerP1Box.getSelected() == controllerP2Box.getSelected()) {
                    if(controllerP1Box.getSelected() == Configuration.ControllerEnum.WASD)
                        controllerP2Box.setSelected(Configuration.ControllerEnum.ARROW_KEYS);
                    else {
                        controllerP2Box.setSelected(Configuration.ControllerEnum.WASD);
                    }
                }
            }
        });

        controllerP2Box.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent event, Actor actor) {
                if (controllerP2Box.getSelected() == controllerP1Box.getSelected()) {
                    controllerP1Box.setSelected(Configuration.ControllerEnum.WASD);
                }
            }
        });

        // Start button
        TextButton startButton = new TextButton("Start Game", skin);
        startButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                startGame();
            }
        });

        // Layout
        table.add(title).colspan(2).padBottom(40);
        table.row();

        table.add(new Label("Difficulty:", skin)).pad(10);
        table.add(difficultyBox).pad(10);
        table.row();

        table.add(new Label("Ball Mode:", skin)).pad(10);
        table.add(ballBox).pad(10);
        table.row();

        table.add(new Label("Player 1 Controls:", skin)).pad(10);
        table.add(controllerP1Box).pad(10);
        table.row();

        table.add(new Label("Player 2 Controls:", skin)).pad(10);
        table.add(controllerP2Box).pad(10);
        table.row();

        table.add(startButton).colspan(2).padTop(30).width(300).height(60);
    }

    private void startGame() {
        Configuration config = new Configuration(
            ballBox.getSelected(),
            difficultyBox.getSelected(),
            controllerP1Box.getSelected(),
            controllerP2Box.getSelected()
        );

        main.setScreen(new GameScreen(main, camera, viewport, config)); // Your GameScreen
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.DARK_GRAY);

        stage.act(delta);
        stage.draw();
    }

    @Override public void resize(int width, int height) {
        viewport.update(width, height, true);
    }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {
        stage.dispose();
        skin.dispose();
    }
}
