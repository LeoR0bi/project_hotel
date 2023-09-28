package hu.progmasters.hotel.config;

public enum UserRole {
    ROLE_ADMIN("admin"),
    ROLE_VISITOR("visitor"),
    ROLE_USER("user"),
    ROLE_EMPLOYEE("EMPLOYEE");



    private final String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
