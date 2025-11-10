package org.example.game;

import java.util.ArrayList;
import java.util.List;

public class UniversalRentangleDesk implements RectangleDesk {

    private final int width;
    private final int height;
    private final int x;
    private final int y;

    public UniversalRentangleDesk(int x, int y, int width, int height) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }

    @Override
    public int width() {
        return this.width;
    }

    @Override
    public int height() {
        return this.height;
    }

    @Override
    public int x() {
        return this.x;
    }

    @Override
    public int y() {
        return this.y;
    }

    @Override
    public List<Coord> getAllCoords() {
        List<Coord> coords = new ArrayList<>();
        for (int x = x(); x < x() + width(); x++) {
            for (int y = y(); y < y() + height(); y++) {
                coords.add(new Coord(x, y));
            }
        }
        return coords;
    }

    @Override
    public List<Coord> getAllSurroundingCoords() {
        List<Coord> coords = new ArrayList<>();
        for (int x = x() - 1; x <= x() + width(); x++) {
            coords.add(new Coord(x, y() - 1));
            coords.add(new Coord(x, y() + height()));
        }
        for (int y = y(); y < y() + height(); y++) {
            coords.add(new Coord(x() - 1, y));
            coords.add(new Coord(x() + width(), y));
        }
        return coords;
    }
}
