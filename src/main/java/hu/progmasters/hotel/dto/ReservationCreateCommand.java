package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationCreateCommand {

    @NotNull(message = "Must not be null!")
    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", message = "Must be a well-formed email address!")
    @Size(max = 100, message = "Size must be under 100!")
    private String email;

    @Future(message = "Must be in the future!")
    @NotNull(message = "Must not be null!")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @Future(message = "Must be in the future!")
    @NotNull(message = "Must not be null!")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;


}
