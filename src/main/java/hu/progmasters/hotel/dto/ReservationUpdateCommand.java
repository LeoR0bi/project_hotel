package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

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
public class ReservationUpdateCommand {

    @NotBlank
    @Size(min = 3, max = 100)
    @Schema(description = "Email address provided when booking", example = "example@email.com")
    private String email;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Future
    @Schema(description = "Reservation's start date", example = "2023-11-04")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Future
    @Schema(description = "Reservation's end date", example = "2023-11-14")
    private LocalDate endDate;
    @NotNull
    @Schema(description = "Please give me number of guest.", example = "12")
    private Integer numberOfPeople;
    @NotNull
    @Schema(description = "Please give me number of rooms.", example = "6")
    private Integer numberOfRequestedRooms;
}
