package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GuestUpdateCommand {

    @NotBlank(message = "must not be blank")
    @Size(min = 8, max = 50)
    private String password;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String firstName;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String lastName;

    @NotNull(message = "must not be null")
    @Min(1)
    @Max(30)
    private Integer phoneNumber;

    @NotBlank(message = "must not be blank")
    @Size(max = 200)
    private String address;

}
