package org.example.game;

import org.example.InputLines;

import java.util.ArrayList;
import java.util.List;

public class Parser {

    private final InputLines inputLines;

    public Parser(InputLines inputLines) {
        this.inputLines = inputLines;
    }

    public Context parse() {
        int roomNumber = inputLines.nextInt();
        ArrayList<Room> rooms = new ArrayList<>();
        for (int i = 0; i < roomNumber; i++) {
            List<Integer> roomLine = inputLines.nextInts();
            assertListSize(roomLine, 4);
            rooms.add(new Room(i, roomLine.get(0), roomLine.get(1), roomLine.get(2), roomLine.get(3)));
        }
        return new Context(rooms);
    }

    private void assertListSize(List<?> roomLength, int size) {
        if (roomLength.size() != size) {
            throw new IllegalStateException("Wrong number of params in line: " + inputLines.currentDebugLine());
        }
    }
}
