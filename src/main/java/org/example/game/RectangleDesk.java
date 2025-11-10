package org.example.game;

import java.util.ArrayList;
import java.util.List;

public interface RectangleDesk extends Desk {

    int width();

    int height();

    default List<Coord> getAllNextSurroundingCoords() {
        List<Coord> coords = new ArrayList<>();
        for (int x = x() - 2; x < x() + width() + 2; x++) {
            coords.add(new Coord(x, y() - 2));
            coords.add(new Coord(x, y() + height() + 1));
        }
        for (int y = y() - 1; y < y() + height() + 1; y++) {
            coords.add(new Coord(x() - 2, y));
            coords.add(new Coord(x() + width() + 1, y));
        }
        return coords;
    }
}
