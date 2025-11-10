package org.example.game;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class CircleRoomPlanner {

    private final Room room;
    private final boolean favorWalls;
    private final boolean stronglyFavorWalls;
    private final boolean disfavorWalls;
    private int deskCount = 0;

    public CircleRoomPlanner(Room room, boolean favorWalls, boolean stronglyFavorWalls, boolean disfavorWalls) {
        this.room = room;
        this.favorWalls = favorWalls;
        this.stronglyFavorWalls = stronglyFavorWalls;
        this.disfavorWalls = disfavorWalls;
    }


    public boolean plan() {
        for (int y = 0; y < room.getHeight(); y++) {
            for (int x = 0; x < room.getWidth(); x++) {
                Optional<DeskProposition> propositionFor = getPropositionFor(new Coord(x, y))
                        .min(Comparator.comparingDouble(DeskProposition::cost));
                if (propositionFor.isPresent()){
                    boolean deskAdded = room.getMap().tryAddDesk(propositionFor.get().desk(), deskCount + 1);
                    if (deskAdded) {
                        deskCount++;
                        if (deskCount > room.getNumberOfDesks()) {
                            throw new IllegalStateException("Too many desks");
                        }
                    }
                }
            }
        }

        if (deskCount != room.getNumberOfDesks()) {
            System.out.println("Wrong number od desks for room: " + room.getId() + " (" + room.getWidth() + ":"
                    + room.getHeight() + ")" + ". Planed: " + deskCount
                    + ". Needed: " + room.getNumberOfDesks());
            return false;
//            throw new IllegalStateException("Wrong number od desks");
        } else {
            return true;
        }
    }


    private Stream<DeskProposition> getPropositionFor(Coord coord) {
        return getAvailableDesksFor(coord.x(), coord.y()).stream()
                .flatMap(this::calculateDeskPropositionFor);

    }

    private Stream<DeskProposition> calculateDeskPropositionFor(Desk desk) {
        List<Coord> deskCoords = desk.getAllCoords();
        List<Coord> surroundingCoords = desk.getAllSurroundingCoords();
        if (room.getMap().canDeskBeAdded(deskCoords, surroundingCoords)) {
            double usedFieldsValue = surroundingCoords
                    .stream().mapToDouble(coord -> room.getMap().getField(coord).getValue())
                    .sum();
            int deskSize = Math.max(desk.width(), desk.height());
            long outside = surroundingCoords.stream().filter(coord -> {
                return coord.x() < deskSize
                        || coord.x() >= room.getWidth() - deskSize
                        || coord.y() < deskSize
                        || coord.y() >= room.getHeight() - deskSize;
            }).count();
            if (outside > 0 && favorWalls) {
                usedFieldsValue -= 0.5f;
            }
            if (outside > 0 && stronglyFavorWalls) {
                usedFieldsValue += outside / deskSize;
            }
            if (outside > 0 && disfavorWalls) {
                usedFieldsValue += 0.5f;
            }
            return Stream.of(new DeskProposition(desk, usedFieldsValue));
        }
        return Stream.empty();
    }


    private List<Desk> getAvailableDesksFor(int x, int y) {
        return List.of(
                new UniversalRentangleDesk(x, y, room.getDeskLength(), 1),
                new UniversalRentangleDesk(x, y, 1, room.getDeskLength())
        );
    }
}
