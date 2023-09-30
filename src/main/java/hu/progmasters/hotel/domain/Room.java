package hu.progmasters.hotel.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Room {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Integer numberOfBeds;
    private Integer pricePerNight;
    private String description;
    @Column(columnDefinition = "boolean default true")
    private boolean free;
    @ManyToOne
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;

    @OneToMany (mappedBy = "room")
    private List<RoomImageUrl> roomImageUrlList;

}
