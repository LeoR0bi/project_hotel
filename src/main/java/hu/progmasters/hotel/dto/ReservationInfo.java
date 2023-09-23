package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationInfo {

    @Schema(example = "null")
    private Integer id;

    @Schema(example = "null")
    private String email;

    @Schema(example = "null")
    private LocalDate startDate;

    @Schema(example = "null")
    private LocalDate endDate;

}
