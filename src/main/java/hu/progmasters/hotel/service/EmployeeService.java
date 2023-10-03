package hu.progmasters.hotel.service;

import hu.progmasters.hotel.config.UserRole;
import hu.progmasters.hotel.domain.Employee;
import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.dto.*;
import hu.progmasters.hotel.exception.EmailAddressAlreadyExistsException;
import hu.progmasters.hotel.exception.EmployeeNotFoundByIdException;
import hu.progmasters.hotel.exception.WrongPasswordException;
import hu.progmasters.hotel.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService implements UserDetailsService {

    private EmployeeRepository employeeRepository;
    private ModelMapper modelMapper;
    private PasswordEncoder passwordEncoder;
    private EmailService emailService;


    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper,
                           PasswordEncoder passwordEncoder, EmailService emailService) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    public EmployeeInfo saveEmployee(EmployeeCreateCommand command) {
        Optional<Employee> registrationEmail = employeeRepository.findByEmail(command.getEmail());
        if (registrationEmail.isPresent()) {
            throw new EmailAddressAlreadyExistsException(command.getEmail());
        } else {
            Employee employeeToSave = modelMapper.map(command, Employee.class);
            employeeToSave.setPassword(passwordEncoder.encode(command.getPassword()));
            employeeToSave.setRoles(List.of(UserRole.ROLE_EMPLOYEEUSER));
            Employee savedEmployee = employeeRepository.save(employeeToSave);
            emailService.notifyUser(command.getEmail(), "Registration", "Your registration was successful. This is your id for loggin in: " + savedEmployee.getId());
            return modelMapper.map(savedEmployee, EmployeeInfo.class);
        }
    }

    public EmployeeInfo loginEmployee(EmployeeLoginCommand command) {
        Employee employeeToLogin = findEmployeeById(command.getId());
        if (!passwordEncoder.matches(command.getPassword(), employeeToLogin.getPassword())) {
            throw new WrongPasswordException();
        }
        return modelMapper.map(employeeToLogin, EmployeeInfo.class);
    }

    public Employee findEmployeeById(Integer employeeId) {
        Optional<Employee> employeeOptional = employeeRepository.findById(employeeId);
        if (employeeOptional.isEmpty()) {
            throw new EmployeeNotFoundByIdException(employeeId);
        }
        return employeeOptional.get();
    }

    public void deleteEmployee(Integer employeeId) {
        Employee toDelete = findEmployeeById(employeeId);
        employeeRepository.delete(toDelete);
    }

    public List<EmployeeFullInfo> listEmployees() {
        return employeeRepository.getAllEmployees().stream()
                .map(employee -> modelMapper.map(employee, EmployeeFullInfo.class))
                .collect(Collectors.toList());
    }

    public EmployeeFullInfo updateEmployeeData(Integer employeeId, EmployeeUpdateCommand command) {
        Employee employeeToUpdate = findEmployeeById(employeeId);
        modelMapper.map(command, employeeToUpdate);
        return modelMapper.map(employeeToUpdate, EmployeeFullInfo.class);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws EmailAddressAlreadyExistsException {

        Employee employee = employeeRepository.findById(Integer.valueOf(email))
                .orElseThrow(() -> new EmailAddressAlreadyExistsException("email not found"));

        String[] roles = employee.getRoles().stream()
                .map(Enum::toString)
                .toArray(String[]::new);

        return User
                .withUsername(String.valueOf(employee.getId()))
                .authorities(AuthorityUtils.createAuthorityList(roles))
                .password(employee.getPassword())
                .build();

    }
}