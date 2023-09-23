package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomInfo {

    @Schema(description = "Room's name", example = "401")
    private String name;

    @Schema(description = "Number of beds", example = "5")
    private Integer numberOfBeds;

    @Schema(description = "Price the room", example = "30000")
    private Integer pricePerNight;

    @Schema(description = "Description")
    private String description;


    private List<ReservationInfo> reservationInfos;
}
