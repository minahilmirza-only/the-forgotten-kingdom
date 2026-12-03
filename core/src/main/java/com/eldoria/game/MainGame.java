package com.eldoria.game;

import com.badlogic.gdx.Game;
import com.eldoria.game.screens.GameScreen;

public class MainGame extends Game {
    @Override
    public void create() {
        setScreen(new GameScreen(this));
    }

    @Override
    public void dispose() {
        super.dispose();
        getScreen().dispose();
    }
}