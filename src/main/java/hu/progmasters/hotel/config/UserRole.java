package hu.progmasters.hotel.config;

public enum UserRole {
    ROLE_VISITOR("VISITOR"),
    ROLE_GUESTUSER("GUEST"),
    ROLE_EMPLOYEEUSER("EMPLOYEE"),
    ROLE_ADMIN("ADMIN");

    private final String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

}
