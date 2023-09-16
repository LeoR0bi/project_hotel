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


    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")
    @NotNull
    @Email
    private String email;


    @Pattern(regexp = "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#_?!@$%^&*-]).{8,}$")
    @NotNull
    private String password;

//Has minimum 8 characters in length. Adjust it by modifying {8,}
//At least one uppercase English letter. You can remove this condition by removing (?=.*?[A-Z])
//At least one lowercase English letter.  You can remove this condition by removing (?=.*?[a-z])
//At least one digit. You can remove this condition by removing (?=.*?[0-9])
//At least one special character,  You can remove this condition by removing (?=.*?[#?!@$%^&*-])

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String firstName;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String lastName;

    @Pattern(regexp = "^\\+\\d{8,15}$")
    @NotNull
    private String phoneNumber;

    @NotBlank(message = "must not be blank")
    @Size(max = 200)
    private String address;

    @NotNull(message = "must not be null")
    @Past
    private LocalDate birthDate;

}

