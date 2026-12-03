package com.eldoria.game.core;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

public class RoomArea {
    public final Array<Rectangle> walls = new Array<>();

    public RoomArea() {
        // Area 1 (Forgotten Entrance) ki sample walls (x, y, width, height)
        walls.add(new Rectangle(40, 40, 560, 20));   // Neeche ki deewar
        walls.add(new Rectangle(40, 300, 560, 20));  // Upar ki deewar
        walls.add(new Rectangle(40, 60, 20, 240));   // Baayein (left) deewar
        walls.add(new Rectangle(580, 60, 20, 240));  // Daayein (right) deewar
        walls.add(new Rectangle(260, 150, 100, 24)); // Beech mein ek choti obstacle wall
    }
}
