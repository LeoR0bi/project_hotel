package hu.progmasters.hotel.exception;

public class GuestNotFoundByIdException extends RuntimeException {

    private final Integer guestId;

    public GuestNotFoundByIdException(Integer guestId) {
        this.guestId = guestId;
    }

    public Integer getGuestId() {
        return guestId;
    }
}
