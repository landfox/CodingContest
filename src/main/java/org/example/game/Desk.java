package org.example.game;

import java.util.List;

public interface Desk {

    int x();

    int y();

    int width();

    int height();

    List<Coord> getAllCoords();

    List<Coord> getAllSurroundingCoords();

    List<Coord> getAllNextSurroundingCoords();
}
