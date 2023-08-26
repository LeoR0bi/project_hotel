package hu.progmasters.hotel.repository;

import hu.progmasters.hotel.domain.Reservation;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Repository
public class ReservationRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Reservation saveReservation(Reservation toSave) {
        entityManager.persist(toSave);
        return toSave;
    }
}
