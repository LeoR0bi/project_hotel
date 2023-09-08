package hu.progmasters.hotel.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import hu.progmasters.hotel.domain.Room;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.ManyToOne;
import javax.validation.constraints.Future;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;

//@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ReservationUpdate {

    @NotBlank
    @Size(min = 3, max = 100)
    private String email;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
//    @Future
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
//    @Future
    private LocalDate endDate;

}
