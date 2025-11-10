package org.example.game;

import java.util.List;

public record Desk(int x, int y) {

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

    public List<Coord> getAllRotatedCoords() {
        return List.of(new Coord(x, y), new Coord(x, y + 1), new Coord(x, y + 2));
    }

    public List<Coord> getAllSurroundingRotatedCoords() {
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
}
