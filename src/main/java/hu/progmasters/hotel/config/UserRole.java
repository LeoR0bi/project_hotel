package hu.progmasters.hotel.config;

public enum UserRole {
    ROLE_VIEWER("VIEWER"),
    ROLE_GUEST_USER("GUEST"),
    ROLE_EMPLOYEE_USER("EMPLOYEE"),
    ROLE_ADMIN("ADMIN");

    private final String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

}
