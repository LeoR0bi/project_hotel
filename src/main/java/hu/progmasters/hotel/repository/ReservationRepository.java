package hu.progmasters.hotel.repository;

import hu.progmasters.hotel.domain.Reservation;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Repository
public class ReservationRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public Optional<Reservation> findById(Integer id) {
        return Optional.ofNullable(entityManager.find(Reservation.class, id));
    }

    public void delete(Reservation reservation) {
        entityManager.remove(reservation);
    }

    public Reservation saveReservation(Reservation toSave) {
        entityManager.persist(toSave);
        return toSave;
    }

    public List<Reservation> listAllReservations() {
        return entityManager.createQuery("select r from Reservation r", Reservation.class)
                .getResultList();
    }
}


