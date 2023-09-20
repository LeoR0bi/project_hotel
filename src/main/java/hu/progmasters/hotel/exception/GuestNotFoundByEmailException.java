package hu.progmasters.hotel.exception;

public class GuestNotFoundByEmailException extends RuntimeException {
    private final String email;

    public GuestNotFoundByEmailException(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
