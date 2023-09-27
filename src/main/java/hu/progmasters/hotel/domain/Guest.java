package hu.progmasters.hotel.domain;

import hu.progmasters.hotel.config.UserRole;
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
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "guestId")
    private Integer id;

    private String email;

    private String password;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String address;

    private LocalDate birthDate;

    private boolean enabled;
    private String activation;
    @OneToMany(mappedBy = "guest")
    private List<Reservation> reservations;

//    @Enumerated(EnumType.STRING)
//    @ElementCollection(fetch = FetchType.EAGER)
//    @JoinTable(name = "user_role")
//    private List<UserRole> roles;

}
