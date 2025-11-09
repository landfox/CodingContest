package org.example.game;

import org.example.SublevelFiles;

public class Level2 {

    private final Context context;
    private final SublevelFiles sublevelFiles;

    public Level2(Context context, SublevelFiles sublevelFiles) {
        this.context = context;
        this.sublevelFiles = sublevelFiles;
    }

    public void run() {
        context.rooms()
                .forEach(this::calculateRoom);
    }

    private void calculateRoom(Room room) {

        int tableId = 0;
        for (int y = 0; y < room.yLength(); y++) {
            for (int x = 0; x < room.getTableXLength(); x++) {
                tableId++;
                sublevelFiles.write(tableId + " " + tableId + " " + tableId + " ");
            }
            sublevelFiles.newLine();
        }
        sublevelFiles.newLine();

    }


}
