package hu.progmasters.hotel.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String email;

    private LocalDate startDate;

    private LocalDate endDate;
    private Integer numberOfPeople;
    private Integer numberOfRequestedRooms;

    @OneToMany(mappedBy = "reservation")
    private List<Room> rooms;

    @ManyToOne
    @JoinColumn(name = "guest_id")
    private Guest guest;

}
