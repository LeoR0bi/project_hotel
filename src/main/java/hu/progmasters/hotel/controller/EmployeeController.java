package hu.progmasters.hotel.controller;

import hu.progmasters.hotel.dto.*;
import hu.progmasters.hotel.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("api/employees")
@Slf4j
@Tag(name = "Employee queries")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/registration")
    @Operation(summary = "Save a new employee of the hotel")
    @ApiResponse(responseCode = "201", description = "The employee has been saved")
    public ResponseEntity<EmployeeInfo> saveEmployeeRegistration(@Valid @RequestBody EmployeeCreateCommand command) {
        log.info("Http request, POST /api/employees/registration, command: " + command.toString());
        EmployeeInfo saveEmployee = employeeService.saveEmployee(command);
        log.info("Employee has been successfully saved");
        return new ResponseEntity<>(saveEmployee, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(summary = "Login the employee")
    @ApiResponse(responseCode = "200", description = "The login successful")
//    @Secured({"ROLE_EMPLOYEEUSER"})
    public ResponseEntity<EmployeeInfo> login(@Valid @RequestBody EmployeeLoginCommand command) {
        log.info("Http request, POST /api/employees/login, body: " + command.toString());
        EmployeeInfo info = employeeService.loginEmployee(command);
        return new ResponseEntity<>(info, HttpStatus.OK);
    }

    @PutMapping("/update/{employeeId}")
    @Operation(summary = "Update an employee's data")
    @ApiResponse(responseCode = "200", description = "Employee's data has been updated")
//    @Secured({"ROLE_EMPLOYEEUSER", "ROLE_ADMIN"})
    public ResponseEntity<EmployeeFullInfo> modifyEmployeeData(@PathVariable("employeeId") Integer employeeId,
                                                               @Valid @RequestBody EmployeeUpdateCommand command) {
        log.info("Http request, PUT /api/employees/update/{employeeId} update " + employeeId +
                "with command: " + command.toString());
        EmployeeFullInfo updatedEmployeeData = employeeService.updateEmployeeData(employeeId, command);
        return new ResponseEntity<>(updatedEmployeeData, HttpStatus.OK);
    }

    @GetMapping("/listEmployees")
//    @Secured({"ROLE_ADMIN"})
    @Operation(summary = "List all employees")
    @ApiResponse(responseCode = "200", description = "Employees have been listed")
    public ResponseEntity<List<EmployeeFullInfo>> listAllEmployees() {
        log.info("Http request, GET /api/employees/listEmployees");
        List<EmployeeFullInfo> employeeData = employeeService.listEmployees();
        return new ResponseEntity<>(employeeData, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{employeeId}")
    @Operation(summary = "Delete a employee by id")
    @ApiResponse(responseCode = "200", description = "The employee has been deleted")
//    @Secured({"ROLE_ADMIN"})
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable("employeeId") Integer employeeId) {
        log.info("Http request, DELETE /api/employees/delete, delete employee: {}", employeeId);
        employeeService.deleteEmployee(employeeId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
