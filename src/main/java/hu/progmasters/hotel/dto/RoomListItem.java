package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * Created by szfilep.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomListItem {

    private String name;

    private Integer numberOfBeds;

    private Integer pricePerNight;


}
