package hu.progmasters.hotel.repository;

import hu.progmasters.hotel.domain.Guest;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.Optional;

@Repository
public class GuestRepository {

    @PersistenceContext
    private EntityManager entityManager;


    public Guest save(Guest guestToSave) {
        entityManager.persist(guestToSave);
        return guestToSave;
    }

    public Optional<Guest> findById(Integer id) {
        return Optional.ofNullable(entityManager.find(Guest.class, id));
    }

    public void delete(Guest guest) {
        entityManager.remove(guest);
    }


}
