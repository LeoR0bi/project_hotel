package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GuestCreateCommand {


    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String email;

    @NotBlank(message = "must not be blank")
    @Size(min = 8, max = 50)
    private String password;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String firstName;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String surName;

    @NotNull(message = "must not be null")
    @Min(1)
    @Max(30)
    private Integer phoneNumber;

    @NotBlank(message = "must not be blank")
    @Size(min = 1, max = 200)
    private String address;

    @NotNull(message = "must not be null")
    @Past
    @DateTimeFormat
    private Date birthDate;

}

