package hu.progmasters.hotel.exception;

public class EmployeeNotFoundByIdException extends RuntimeException {

    private final Integer employeeId;

    public EmployeeNotFoundByIdException(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }
}
