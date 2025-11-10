package org.example.game;

import org.example.SublevelFiles;

public class Level6 {

    private final Context context;
    private final SublevelFiles sublevelFiles;

    public Level6(Context context, SublevelFiles sublevelFiles) {
        this.context = context;
        this.sublevelFiles = sublevelFiles;
    }

    public void run() {
        context.rooms()
                .forEach(this::calculateRoom);
    }

    private void calculateRoom(Room room) {
        RoomPlanner planner = new RoomPlanner(room, false, false, false);
        boolean done = planner.plan();
        if (!done) {
            room = room.cleanCopy();
            planner = new RoomPlanner(room, false, false,true);
            done = planner.plan();
            if (!done) {
                room = room.cleanCopy();
                planner = new RoomPlanner(room, true, false,false);
                done = planner.plan();
                if (!done) {
                    room = room.cleanCopy();
                    planner = new RoomPlanner(room, false, true,false);
                    done = planner.plan();
                    if (!done) {
                        room = room.cleanCopy();
                        BasicRoomPlanner planner2 = new BasicRoomPlanner(room, false, false,true);
                        done = planner2.plan();
                        if (!done) {
//                    throw new IllegalStateException("sad for room: " + room.getId());
                            System.out.println("sad for room: " + room);
                        }
                    }
                }
            }
        }


        sublevelFiles.writeLine("Room: " + room.getId());
        for (int y = 0; y < room.getHeight(); y++) {
            for (int x = 0; x < room.getWidth(); x++) {
                int deskId = room.getMap().getField(x, y).getDeskId();
                String sign = deskId > 0 ? "X" : ".";
//                sublevelFiles.write(sign);
                if (deskId < 10) {
                    sublevelFiles.write("0");
                }
                sublevelFiles.write(deskId + " ");
            }
            sublevelFiles.newLine();
        }
        sublevelFiles.newLine();

    }


}
