package hu.progmasters.hotel.exception;

public class EmailAddressAlreadyExistsException extends RuntimeException {

    private String email;

    public EmailAddressAlreadyExistsException(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
