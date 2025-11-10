package org.example.game;

public class RoomField {

    public static final int EMPTY_ID = 0;
    public static final RoomField UNAVAILABLE = new RoomField(-1);
    private int deskId = EMPTY_ID;

    public RoomField() {
        this.deskId = EMPTY_ID;
    }

    private RoomField(int deskId) {
        this.deskId = deskId;
    }

    public int getDeskId() {
        return deskId;
    }

    public void setDeskId(int deskId) {
        this.deskId = deskId;
    }

    public boolean isEmpty() {
        return deskId == 0;
    }
}
