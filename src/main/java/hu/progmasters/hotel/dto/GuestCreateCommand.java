package hu.progmasters.hotel.dto;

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


    @NotBlank(message = "must not be blank")
//    @Size(min = 3, max = 200)
    @Email
    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")
    private String email;

    @NotBlank(message = "must not be blank")
    @Size(min = 8, max = 50)
    private String password;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String firstName;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String lastName;

    @NotBlank(message = "must not be null")
//    @Pattern(regexp = "^[+][0-9]{1,3}[-][[(]{0,1}[0-9]+[-)\\s]{0,1}]*[0-9]{4}$")
    private String phoneNumber;

    @NotBlank(message = "must not be blank")
    @Size(max = 200)
    private String address;

    @NotNull(message = "must not be null")
    @Past
    @DateTimeFormat
    private LocalDate birthDate;

}

