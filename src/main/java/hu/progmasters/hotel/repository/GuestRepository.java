package hu.progmasters.hotel.repository;

import hu.progmasters.hotel.domain.Guest;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Repository
public class GuestRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Guest save(Guest guestToSave) {
        entityManager.persist(guestToSave);
        return guestToSave;
    }
}
