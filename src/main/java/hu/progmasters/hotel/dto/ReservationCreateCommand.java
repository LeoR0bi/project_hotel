package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationCreateCommand {

    @NotBlank(message = "Must not be blank!")
    @Size(min = 3, max = 100)
    private String guestName;

    @Future
    @NotNull(message = "Must not be null!")
    private LocalDate startDay;

    @Future
    @NotNull(message = "Must not be null!")
    private LocalDate endDay;

}
