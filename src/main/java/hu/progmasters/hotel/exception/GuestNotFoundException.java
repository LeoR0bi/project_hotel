package hu.progmasters.hotel.exception;

public class GuestNotFoundException extends RuntimeException {

    private final Long guestId;

    public GuestNotFoundException(Long guestId) {
        this.guestId = guestId;
    }

    public Long getGuestId() {
        return guestId;
    }
}
