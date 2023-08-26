package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationInfo {

    private Long id;
    private String guestName;
    private LocalDate startDate;
    private LocalDate endDate;

}
