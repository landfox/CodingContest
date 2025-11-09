package org.example.game;

import org.example.SublevelFiles;

public class Level1 {

    private final Context context;
    private final SublevelFiles sublevelFiles;

    public Level1(Context context, SublevelFiles sublevelFiles) {
        this.context = context;
        this.sublevelFiles = sublevelFiles;
    }

    public void run() {
        context.rooms()
                .forEach(this::calculateRoom);
    }

    private void calculateRoom(Room room) {
        int roomCapacity = room.xLength() * room.yLength() / 3;
        sublevelFiles.writeLine(String.valueOf(roomCapacity));
    }


}
