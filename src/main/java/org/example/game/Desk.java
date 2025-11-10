package org.example.game;

import java.util.List;

public record Desk(int x, int y) {

    public List<Coord> getAllCoords() {
        return List.of(new Coord(x, y), new Coord(x + 1, y), new Coord(x + 2, y));
    }

    public List<Coord> getAllRotatedCoords() {
        return List.of(new Coord(x, y), new Coord(x, y + 1), new Coord(x, y + 2));
    }
}
