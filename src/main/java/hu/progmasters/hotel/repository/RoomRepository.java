package hu.progmasters.hotel.repository;

import hu.progmasters.hotel.domain.Room;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Repository
public class RoomRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public Room roomSave(Room toSave) {
        entityManager.persist(toSave);
        return toSave;
    }
public List<Room> freeRooms (Integer numberNeedRoom){
    return entityManager.createQuery("SELECT r FROM Room r where r.free=true AND r.id IN (:numberNeedRoom)", Room.class)
            .setParameter("numberNeedRoom", numberNeedRoom)
            .getResultList();

}
    public List<Room> findAll() {
        return entityManager.createQuery("SELECT r FROM Room r", Room.class)
                .getResultList();
    }

    public Optional<Room> findById(Integer id) {
        return Optional.ofNullable(entityManager.find(Room.class, id));
    }

    public void delete(Room delete) {
        entityManager.remove(delete);
    }
}
