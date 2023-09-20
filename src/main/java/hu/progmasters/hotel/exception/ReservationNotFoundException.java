package hu.progmasters.hotel.exception;

public class ReservationNotFoundException extends RuntimeException {
    private final Integer id;

    public ReservationNotFoundException(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}
