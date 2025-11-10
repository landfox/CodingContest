package org.example.game;

public final class Room {

    private final int id;
    private final int width;
    private final int height;
    private final int numberOfDesks;
    private final int deskLength;
    private final RoomMap map;

    public Room(int id, int width, int height, int numberOfDesks, int deskLength) {
        this.id = id;
        this.numberOfDesks = numberOfDesks;
        this.deskLength = deskLength;
        this.map = new RoomMap(width, height);
        this.width = width;
        this.height = height;
    }

    public Room cleanCopy(){
        return new Room(id, width, height, numberOfDesks, deskLength);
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

    public int getDeskLength() {
        return deskLength;
    }

    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", width=" + width +
                ", height=" + height +
                ", numberOfDesks=" + numberOfDesks +
                ", deskLength=" + deskLength +
                '}';
    }
}
