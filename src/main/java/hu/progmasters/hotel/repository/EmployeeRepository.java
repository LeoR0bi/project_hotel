package hu.progmasters.hotel.repository;

import hu.progmasters.hotel.domain.Employee;
import org.springframework.web.bind.annotation.RestController;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Employee save(Employee employeeToSave) {
        entityManager.persist(employeeToSave);
        return employeeToSave;
    }

    public Optional<Employee> findById(Integer id) {
        return Optional.ofNullable(entityManager.find(Employee.class, id));
    }

    public Optional<Employee> findByEmail(String email) {
        try {
            return Optional.ofNullable(entityManager.createQuery("select e from Employee e where e.email=:email",
                            Employee.class)
                    .setParameter("email", email)
                    .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    public void delete(Employee employee) {
        entityManager.remove(employee);
    }

    public List<Employee> getAllEmployees() {
        return entityManager.createQuery("select e from Employee e", Employee.class)
                .getResultList();
    }
}
