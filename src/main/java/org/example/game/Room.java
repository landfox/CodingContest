package org.example.game;

public final class Room {

    private final int id;
    private final int width;
    private final int height;
    private final int numberOfDesks;
    private final RoomMap map;

    public Room(int id, int width, int height, int numberOfDesks) {
        this.id = id;
        this.numberOfDesks = numberOfDesks;
        this.map = new RoomMap(width, height);
        this.width = width;
        this.height = height;
    }

    public Room cleanCopy(){
        return new Room(id, width, height, numberOfDesks);
    }

    public int getTableXLength() {
        return width / 3;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public RoomMap getMap() {
        return map;
    }

    public int getNumberOfDesks() {
        return numberOfDesks;
    }

    public int getId() {
        return id;
    }
}
