package hu.progmasters.hotel.exception;

public class GuestNotFoundException extends RuntimeException {

    private final Integer guestId;

    public GuestNotFoundException(Integer guestId) {
        this.guestId = guestId;
    }

    public Integer getGuestId() {
        return guestId;
    }
}
