package hu.progmasters.hotel.config;

public enum UserRole {
    ADMIN("admin"),
    GUEST("guest");

    private final String role;


    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
