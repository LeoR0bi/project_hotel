package hu.progmasters.hotel.reservationTest;

import hu.progmasters.hotel.config.InitializeData;
import hu.progmasters.hotel.domain.Reservation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.Objects;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class ReservationDeleteTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;


    @Test
    void test_deleteSuccessful() throws Exception {
        saveTestReservation();
        Reservation reservation = entityManager.find(Reservation.class, 1);
        assertTrue(reservation != null && !Objects.equals(reservation.getEmail(), ""));
        mockMvc.perform(delete("/api/reservation/1")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
        assertNull(entityManager.find(Reservation.class, 1));
    }

    @Test
    void test_reservationNotExists() throws Exception {
        saveTestReservation();
        mockMvc.perform(delete("/api/reservation/2")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("reservationId")))
                .andExpect(jsonPath("$[0].errorMessage", is("Reservation not found by id: 2")));
    }

    private void saveTestReservation() {
        entityManager.createNativeQuery(
                        "INSERT INTO reservation (email, start_date, end_date) VALUES ('ugyiskitorlom@gmail.com', '2023-10-12', '2023-10-24'); ")
                .executeUpdate();
    }
}
