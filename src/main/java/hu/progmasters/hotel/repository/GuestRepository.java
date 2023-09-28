package hu.progmasters.hotel.repository;

import hu.progmasters.hotel.domain.Guest;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import java.util.List;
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

    public Optional<Guest> findByEmail(String email) {
        try {
            return Optional.ofNullable(entityManager.createQuery("select g from Guest  g where  g.email=:email",
                            Guest.class)
                    .setParameter("email", email)
                    .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }


    }
    public Optional<Guest> findByActivation(String code) {
        Guest guestByActivation = null;
        try {
            guestByActivation = entityManager.createQuery("SELECT g from Guest g where g.activation = :activation",
                            Guest.class)
                    .setParameter("activation", code)
                    .getSingleResult();
        } catch (Exception e) {
        }
        return Optional.ofNullable(guestByActivation);
    }

    public List<Guest> getAllGuests() {
        return entityManager.createQuery("select g from Guest g", Guest.class)
                .getResultList();
    }

}
