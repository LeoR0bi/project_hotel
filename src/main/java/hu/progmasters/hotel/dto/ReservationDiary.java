package hu.progmasters.hotel.dto;

import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.domain.Room;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.ManyToOne;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationDiary {

    private Integer id;
    private String email;
    private LocalDate startDate;
    private LocalDate endDate;
//    private Room room;
//    private Integer guest;

}
