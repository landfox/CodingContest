package org.example.game;

public record Room(int xLength, int yLength) {

    public int getTableXLength() {
        return xLength / 3;
    }
}
