package org.example.game;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RoomMap {

    private final int width;
    private final int height;
    private final Map<Integer, Map<Integer, RoomField>> map;

    public RoomMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.map = new HashMap<>();
        for (int x = 0; x < width; x++) {
            map.put(x, new HashMap<>());
            for (int y = 0; y < height; y++) {
                RoomField field = new RoomField();
                map.get(x).put(y, field);
                if (x == 0 || x == width - 1 || y == 0 || y == height - 1) {
                    field.setValue(2.5f);
                } else {
                    field.setValue(1f);
                }
            }
        }
    }

    public RoomField getField(Coord coord) {
        return getField(coord.x(), coord.y());
    }

    public RoomField getField(int x, int y) {
        if (x < 0 || x >= width) {
            return RoomField.UNAVAILABLE;
        }
        if (y < 0 || y >= height) {
            return RoomField.UNAVAILABLE;
        }
        return map.get(x).get(y);
    }

    public boolean tryAddDesk(Desk desk, int id) {
        List<Coord> deskCoords = desk.getAllCoords();
        List<Coord> allSurroundingCoords = desk.getAllSurroundingCoords();
        if (canDeskBeAdded(deskCoords, allSurroundingCoords)) {
            addDesk(deskCoords, allSurroundingCoords, id);
            return true;
        } else {
            return false;
        }
    }

    public boolean canDeskBeAdded(List<Coord> deskCoords, List<Coord> surroundingCoords) {
        boolean allNeededFieldsEmpty = deskCoords.stream().allMatch(coord -> getField(coord).getDeskId() == 0);
        boolean allSurroundingNotTable = surroundingCoords.stream()
                .allMatch(coord -> getField(coord).getDeskId() < 1);
        if (allNeededFieldsEmpty && allSurroundingNotTable) {
            return true;
        } else {
            return false;
        }
    }

    public String print() {
        StringBuilder builder = new StringBuilder();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                builder.append(getField(x, y).getDeskId()).append(" ");
            }
            builder.append("\n");
        }
        builder.append("\n");
        return builder.toString();
    }

    private void addDesk(List<Coord> coords, List<Coord> surroundingCoords, int deskId) {
        coords.forEach(coord -> {
            RoomField field = map.get(coord.x()).get(coord.y());
            field.setDeskId(deskId);
            field.setValue(0);
        });
        surroundingCoords.forEach(coord -> {
            RoomField field = getField(coord);
            if (field.isInsideRoom()){
                field.setValue(-0.00f);
                field.setNextToDesk();
            }
        });
    }
}
