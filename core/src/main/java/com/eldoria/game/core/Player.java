package com.eldoria.game.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Rectangle;

public class Player {
    public float x, y;
    public float speed;
    public Rectangle bounds;

    public Player(float x, float y) {
        this.x = x;
        this.y = y;
        this.speed = 200;
        this.bounds = new Rectangle(x, y, 32, 32);
    }

    public void update(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            y += speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            y -= speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            x -= speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            x += speed * delta;
        }
        bounds.setPosition(x, y);
    }
}