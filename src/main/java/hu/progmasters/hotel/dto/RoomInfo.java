package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomInfo {

    private String name;

    private Integer numberOfBeds;

    private Integer pricePerNight;

    private String description;
    private List<ReservationInfo> reservationInfos;
}
