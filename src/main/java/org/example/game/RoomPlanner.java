package org.example.game;

public class RoomPlanner {

    public void plan(Room room) {
        int deskCount = 0;
        for (int y = 0; y < room.getHeight(); y++) {
            for (int x = 0; x < room.getWidth(); x++) {
                Desk desk = new Desk(x, y);
                boolean deskAdded = room.getMap().tryAddDesk(desk, deskCount + 1);
                if (deskAdded) {
                    deskCount++;
                }
            }
        }
        if (deskCount != room.getNumberOfDesks()) {
            throw new IllegalStateException("Wrong number od desks");
        }
    }
}
