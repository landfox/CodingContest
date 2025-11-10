package org.example.game;

import java.util.List;

public record Desk3x1(int x, int y) implements RectangleDesk {

    public List<Coord> getAllCoords() {
        return List.of(new Coord(x, y), new Coord(x + 1, y), new Coord(x + 2, y));
    }

    public List<Coord> getAllSurroundingCoords() {
        return List.of(
                new Coord(x - 1, y - 1),
                new Coord(x + 0, y - 1),
                new Coord(x + 1, y - 1),
                new Coord(x + 2, y - 1),
                new Coord(x + 3, y - 1),
                new Coord(x - 1, y),
                new Coord(x + 3, y),
                new Coord(x - 1, y + 1),
                new Coord(x + 0, y + 1),
                new Coord(x + 1, y + 1),
                new Coord(x + 2, y + 1),
                new Coord(x + 3, y + 1)
        );
    }

    @Override
    public int width() {
        return 3;
    }

    @Override
    public int height() {
        return 1;
    }
}
