package com.learn.pong;

/*
* Easy:
*   * Ball Size: 15
*   * Speed: 3
* Medium:
*   * Ball Size: 10
*   * Speed: 5
* Hard:
*   * Ball Size: 5
*   * Speed: 10
* PLAYER MODE:
*   * AI
*   * VERSUS
*   * LAY
* */

import com.badlogic.gdx.Game;

public class Main extends Game {


    @Override
    public void create() {
        setScreen(new MenuScreen(this));
    }
}
