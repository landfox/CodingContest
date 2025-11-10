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
                map.get(x).put(y, new RoomField());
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
        boolean allNeededFieldsEmpty = deskCoords.stream().allMatch(coord -> getField(coord).getDeskId() == 0);
        boolean allSurroundingNotTable = desk.getAllSurroundingCoords().stream()
                .allMatch(coord -> getField(coord).getDeskId() < 1);
        if (allNeededFieldsEmpty && allSurroundingNotTable) {
            addDesk(deskCoords, id);
            return true;
        } else {
            return tryAddRotated(desk, id);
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

    private boolean tryAddRotated(Desk desk, int id) {
        List<Coord> rotatedCoords = desk.getAllRotatedCoords();
        boolean allNeededFieldsEmpty = rotatedCoords.stream().allMatch(coord -> getField(coord).getDeskId() == 0);
        boolean allSurroundingNotTable = desk.getAllSurroundingRotatedCoords().stream()
                .allMatch(coord -> getField(coord).getDeskId() < 1);
        if (allNeededFieldsEmpty && allSurroundingNotTable) {
            addDesk(rotatedCoords, id);
            return true;
        } else {
            return false;
        }
    }

    private void addDesk(List<Coord> coords, int deskId) {
        coords.forEach(coord -> map.get(coord.x()).get(coord.y()).setDeskId(deskId));
    }
}
