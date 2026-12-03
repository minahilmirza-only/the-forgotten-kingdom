package com.eldoria.game.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.eldoria.game.MainGame;
import com.eldoria.game.core.Player;
import com.eldoria.game.core.RoomArea;

public class GameScreen implements Screen {
    private final MainGame game;
    private final ShapeRenderer shape;
    private final Player player;
    private final RoomArea roomArea;
    private final OrthographicCamera camera;
    private final FitViewport viewport;

    public GameScreen(MainGame game) {
        this.game = game;
        this.shape = new ShapeRenderer();
        this.player = new Player(100, 100);
        this.roomArea = new RoomArea();
        this.camera = new OrthographicCamera();
        this.viewport = new FitViewport(640, 360, camera);
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        player.update(delta, roomArea.walls);

        camera.position.set(player.x + 16, player.y + 16, 0);
        camera.update();

        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f);
        viewport.apply();
        shape.setProjectionMatrix(camera.combined);

        shape.begin(ShapeRenderer.ShapeType.Filled);

        // Szürke falak kirajzolása
        shape.setColor(0.45f, 0.45f, 0.5f, 1f);
        for (Rectangle wall : roomArea.walls) {
            shape.rect(wall.x, wall.y, wall.width, wall.height);
        }

        // Zöld játékos kirajzolása
        shape.setColor(0.2f, 0.8f, 0.4f, 1f);
        shape.rect(player.x, player.y, 32, 32);

        shape.end();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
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
        shape.dispose();
    }
}