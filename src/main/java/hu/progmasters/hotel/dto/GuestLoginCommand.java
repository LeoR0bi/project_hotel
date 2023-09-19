package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class GuestLoginCommand {

    @NotBlank(message = "must not be blank")
    @Email
    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")
    @Schema(description = "Guest's email", example = "example@email.com")
    private String email;

    @NotBlank(message = "must not be blank")
    @Size(min = 8, max = 50)
    @Schema(description = "Guest's password", example = "Pg+gJ6/r72f%2=sA")
    private String password;
}
