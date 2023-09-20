package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GuestUpdateCommand {

    @NotBlank(message = "must not be blank")
    @Size(min = 8, max = 50)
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

    @NotBlank(message = "must not be blank")
    @Schema(description = "Guest's phone number", example = "+36301239876")
    private String phoneNumber;

    @NotBlank(message = "must not be blank")
    @Size(max = 200)
    @Schema(description = "Guest's address", example = "1014, Budapest, Csillag utca 123")
    private String address;

}
