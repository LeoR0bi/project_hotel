package hu.progmasters.hotel.exception;

public class ReservationNotFoundException extends RuntimeException{
    private final Long id;

    public ReservationNotFoundException(Long id){
        this.id=id;
    }

    public Long getId(){
        return id;
    }
}
