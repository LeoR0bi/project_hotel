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
public class GuestCreateCommand {


    @NotNull
    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", message = "must be a well-formed email address")
    @Schema(description = "Guest's email", example = "example@email.com")
    private String email;


    @Pattern(regexp = "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#_?!@$%^&*-]).{8,}$")
    @NotNull
    @Pattern(regexp= "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#_?!@$%^&*-]).{8,}$")
    @Schema(description = "Guest's password", example = "Pg+gJ6/r72f%2=sA")
    private String password;

//Has minimum 8 characters in length. Adjust it by modifying {8,}
//At least one uppercase English letter. You can remove this condition by removing (?=.*?[A-Z])
//At least one lowercase English letter.  You can remove this condition by removing (?=.*?[a-z])
//At least one digit. You can remove this condition by removing (?=.*?[0-9])
//At least one special character,  You can remove this condition by removing (?=.*?[#?!@$%^&*-])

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

    @NotBlank(message = "must not be blank")
    @Size(max = 200)
    @Schema(description = "Guest's address", example = "1014, Budapest, Csillag utca 123")
    private String address;

    @NotNull(message = "must not be null")
    @Past
    @DateTimeFormat
    @Schema(description = "Guest's date of birth", example = "1987-06-05")
    private LocalDate birthDate;

}

