package org.example.game;

public class RoomField {

    public static final int EMPTY_ID = 0;
    public static final RoomField UNAVAILABLE = new RoomField(-1).value(-0.1f);
    private int deskId;
    private float value;
    private boolean nextToDesk = false;

    public RoomField() {
        this.deskId = EMPTY_ID;
        this.value = 0;
    }

    private RoomField(int deskId) {
        this.deskId = deskId;
        this.value = 0;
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

    public float getValue() {
        return value;
    }

    public void setValue(float value) {
        this.value = value;
    }

    public RoomField value(float value) {
        this.value = value;
        return this;
    }

    public void setNextToDesk() {
        this.nextToDesk = true;
    }

    public boolean isNextToDesk() {
        return nextToDesk;
    }

    public boolean isInsideRoom() {
        return deskId != -1;
    }
}
