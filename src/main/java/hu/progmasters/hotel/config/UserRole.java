package hu.progmasters.hotel.config;

public enum UserRole {
    ROLE_ADMIN("admin"),
    ROLE_VISITOR("visitor"),
    ROLE_USER("guest");



    private final String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
