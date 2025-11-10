package org.example.game;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RoomPlanner {

    public static final Random RANDOM = new Random(55654653);
    private final Room room;
    private final boolean favorWalls;
    private final boolean stronglyFavorWalls;
    private final boolean disfavorWalls;
    private Set<Coord> considerCoords = new HashSet<>();
    private int deskCount = 0;

    public RoomPlanner(Room room, boolean favorWalls, boolean stronglyFavorWalls, boolean disfavorWalls) {
        this.room = room;
        this.favorWalls = favorWalls;
        this.stronglyFavorWalls = stronglyFavorWalls;
        this.disfavorWalls = disfavorWalls;
    }


    public boolean plan() {
        addInitialConsiderCoords();
        while (true) {
            boolean deskAddedSuccessfully = tryAddNextDesk();
            if (!deskAddedSuccessfully) {
                break;
            }
            if (deskCount > room.getNumberOfDesks()) {
                throw new IllegalStateException("Too many desks");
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

    private boolean tryAddNextDesk() {
        List<DeskProposition> propositions = considerCoords.stream()
                .flatMap(this::getPropositionFor)
                .toList();
        Optional<DeskProposition> deskProposition = propositions.stream()
                .min(Comparator.comparingDouble(DeskProposition::cost));
        if (deskProposition.isPresent()) {
            boolean deskAdded = room.getMap().tryAddDesk(deskProposition.get().desk(), deskCount + 1);
            if (deskAdded) {
                deskCount++;
                recalculateConsiderCoords(deskProposition.get().desk());
                return true;
            } else {
                throw new IllegalStateException("Proposed desk cannot be added");
            }
        } else {
            return false;
        }
    }

    private void recalculateConsiderCoords(Desk desk) {
        considerCoords.addAll(desk.getAllNextSurroundingCoords());
        considerCoords = considerCoords.stream()
                .filter(coord -> {
                    RoomField field = room.getMap().getField(coord);
                    return field.isEmpty() && !field.isNextToDesk();
                })
                .collect(Collectors.toSet());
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
            usedFieldsValue += RANDOM.nextDouble() * deskSize/2;
            if (outside > 0 && favorWalls) {
                usedFieldsValue -= 0.5f;
            }
            if (outside > 0 && stronglyFavorWalls) {
                usedFieldsValue += outside;
            }
            if (outside > 0 && disfavorWalls) {
                usedFieldsValue += 0.5f;
            }
            return Stream.of(new DeskProposition(desk, usedFieldsValue));
        }
        return Stream.empty();
    }

    private void addInitialConsiderCoords() {
        considerCoords.add(new Coord(0, 0));
        considerCoords.add(new Coord(room.getWidth() - 1, 0));
        considerCoords.add(new Coord(0, room.getHeight() - 1));
        considerCoords.add(new Coord(room.getWidth() - 1, room.getHeight() - 1));
    }

    private List<Desk> getAvailableDesksFor(int x, int y) {
        return List.of(
                new UniversalRentangleDesk(x, y, room.getDeskLength(), 1),
                new UniversalRentangleDesk(x, y, 1, room.getDeskLength())
        );
    }
}
