package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeCreateCommand {


    @NotNull
    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", message = "must be a well-formed email address")
    @Schema(description = "Employee's email", example = "employee@email.com")
    private String email;

    @NotNull
    @Pattern(regexp = "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#_?!@$%^&*-]).{8,}$")
    @Schema(description = "Employee's password", example = "Pg+gJ6/r72f%2=sA")
    private String password;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    @Schema(description = "Employee's first name", example = "Prog")
    private String firstName;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    @Schema(description = "Employee's last name", example = "Tamás")
    private String lastName;

    @Pattern(regexp = "^\\+\\d{8,15}$")
    @NotNull
    @Schema(description = "Employee's phone number", example = "+36301239876")
    private String phoneNumber;

    @NotNull(message = "must not be null")
    @Past
    @DateTimeFormat
    @Schema(description = "Employee's date of birth", example = "1987-06-05")
    private LocalDate birthDate;
}
