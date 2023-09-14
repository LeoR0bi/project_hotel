package hu.progmasters.hotel.guestTest;


import hu.progmasters.hotel.domain.Reservation;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class DeleteGuestRegistrationTest {

    private MockMvc mockMvc;
@Transactional
public class DeleteGuestRegistrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;


    @Test
    void test_deleteSuccessful() throws Exception {
        saveTestRegistrationData();
        Reservation reservation = entityManager.find(Reservation.class,  1);
        assertTrue(reservation != null && !Objects.equals(reservation.getEmail(), ""));
        mockMvc.perform(delete("/api/reservation/1")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
        assertNull(entityManager.find(Reservation.class, 1));
    }



    private void saveTestRegistrationData() {
        entityManager.createNativeQuery(
                        "INSERT INTO guest (email, password, first_name, last_name, phone_number, address, birth_date) " +
                                "VALUES ('jules.elise@email.hu', 'Pipi6_890', 'Jules', 'Elise', '+36301234567', " +
                                "'Budapest', '1989-06-16'); ")
                .executeUpdate();
    }
>>>>>>> c5f945a (tests continue)
}
