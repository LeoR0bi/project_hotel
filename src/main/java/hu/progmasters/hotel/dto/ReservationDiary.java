package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationDiary {

    private Integer id;
    private String email;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer numberOfPeople;
    private Integer numberOfRequestedRooms;
}
