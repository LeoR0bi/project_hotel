package hu.progmasters.hotel.dto;

import hu.progmasters.hotel.domain.Room;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationCreateCommand {

    @NotNull(message = "Must not be null!")
    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", message = "Must be a well-formed email address!")
    @Size(max = 100, message = "Size must be under 100!")
    @Schema(description = "Email address provided when booking", example = "example@email.com")
    private String email;

    @Future(message = "Must be in the future!")
    @NotNull(message = "Must not be null!")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Reservation's start date", example = "2023-10-11")
    private LocalDate startDate;

    @Future(message = "Must be in the future!")
    @NotNull(message = "Must not be null!")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Reservation's end date", example = "2023-10-18")
    private LocalDate endDate;

    @NotNull
//    @Size(min = 1)
    @Schema(description = "Please give me number of guest.", example = "2")
    private Integer numberOfPeople;
    @NotNull
//    @Size(min = 1)
    @Schema(description = "Please give me number of rooms.", example = "1")
    private Integer numberOfRequestedRooms;
}
