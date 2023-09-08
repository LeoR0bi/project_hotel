package hu.progmasters.hotel.dto;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDate;

//@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ReservationUpdateCommand {

    @NotBlank
    @Size(min = 3, max = 100)
    private String email;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Future
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Future
    private LocalDate endDate;

}
