package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeUpdateCommand {

    @NotNull
    @Pattern(regexp = "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#_?!@$%^&*-]).{8,}$")
    @Schema(description = "Guest's password", example = "Pg+gJ6/r72f%2=sA")
    private String password;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    @Schema(description = "Guest's first name", example = "Prog")
    private String firstName;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    @Schema(description = "Guest's last name", example = "János")
    private String lastName;

    @Pattern(regexp = "^\\+\\d{8,15}$")
    @NotNull
    @Schema(description = "Guest's phone number", example = "+36301239876")
    private String phoneNumber;
}
