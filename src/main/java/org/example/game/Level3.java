package org.example.game;

import org.example.SublevelFiles;

public class Level3 {

    private final Context context;
    private final SublevelFiles sublevelFiles;

    public Level3(Context context, SublevelFiles sublevelFiles) {
        this.context = context;
        this.sublevelFiles = sublevelFiles;
    }

    public void run() {
        context.rooms()
                .forEach(this::calculateRoom);
    }

    private void calculateRoom(Room room) {
        RoomPlanner planner = new RoomPlanner();
        planner.plan(room);

        for (int y = 0; y < room.getHeight(); y++) {
            for (int x = 0; x < room.getWidth(); x++) {
                sublevelFiles.write(room.getMap().getField(x, y).getDeskId() + " ");
            }
            sublevelFiles.newLine();
        }
        sublevelFiles.newLine();

    }


}
