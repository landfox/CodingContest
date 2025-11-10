package org.example.game;

import java.util.List;

public record Desk1x3(int x, int y) implements RectangleDesk {

    public List<Coord> getAllCoords() {
        return List.of(new Coord(x, y), new Coord(x, y + 1), new Coord(x, y + 2));
    }

    public List<Coord> getAllSurroundingCoords() {
        return List.of(
                new Coord(x - 1, y - 1),
                new Coord(x - 1, y + 0),
                new Coord(x - 1, y + 1),
                new Coord(x - 1, y + 2),
                new Coord(x - 1, y + 3),
                new Coord(x, y - 1),
                new Coord(x, y + 3),
                new Coord(x + 1, y - 1),
                new Coord(x + 1, y + 0),
                new Coord(x + 1, y + 1),
                new Coord(x + 1, y + 2),
                new Coord(x + 1, y + 3)
        );
    }

    @Override
    public int width() {
        return 1;
    }

    @Override
    public int height() {
        return 3;
    }
}
