package hu.progmasters.hotel.exception;

public class EmailAddressAlreadyExistsExceprion extends RuntimeException{

    private String email;

    public EmailAddressAlreadyExistsExceprion(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
