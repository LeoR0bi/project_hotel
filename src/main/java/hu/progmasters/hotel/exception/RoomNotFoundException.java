package hu.progmasters.hotel.exception;

public class RoomNotFoundException extends RuntimeException {
    private final int roomId;

    public RoomNotFoundException(int roomId) {
        this.roomId = roomId;
    }

    public int getRoomId() {
        return roomId;
    }
}
