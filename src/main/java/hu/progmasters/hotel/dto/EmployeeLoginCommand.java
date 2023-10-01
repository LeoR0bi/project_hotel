package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class EmployeeLoginCommand {

    @NotNull
    @Schema(description = "Employee's id", example = "1234")
    private Integer id;

    @NotBlank(message = "must not be blank")
    @Pattern(regexp = "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#_?!@$%^&*-]).{8,}$")
    @Schema(description = "Employee's password", example = "Pg+gJ6/r72f%2=sA")
    private String password;

}
