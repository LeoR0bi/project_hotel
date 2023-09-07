package hu.progmasters.hotel.reservationTest;

import hu.progmasters.hotel.domain.Reservation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDate;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class ReservationUpdateTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @Test
    void test_reservationNotExists() throws Exception {
        saveTestReservation();
        mockMvc.perform(delete("/api/reservation/220")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("reservationId")))
                .andExpect(jsonPath("$[0].errorMessage", is("Reservation not found by id: 220")));
    }

    @Test
    void test_updateReservation() throws Exception {
        saveTestReservation();
//        Reservation reservation = new Reservation();
//        reservation.setId(1);
//        reservation.setEmail("modositom@gmail.com");
//        reservation.setStartDate(LocalDate.ofEpochDay(2023 - 12 - 12));
//        reservation.setEndDate(LocalDate.ofEpochDay(2023 - 12 - 24));
//     saveTestReservation();
//        mockMvc.perform(MockMvcRequestBuilders
//                        .put("/api/reservation/{reservationId}", 1).param("email","helyes@gmail.com")
//                        .content(new Reservation(1,"modositom@gmail.com","2023-12-12","2023-12-24"))
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .accept(MediaType.APPLICATION_JSON_VALUE))
//                .andExpect(MockMvcResultMatchers.view().name("modositom@gmail.com"));
//                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("modositom@gmail.com"))
//                .andExpect(MockMvcResultMatchers.jsonPath("$.start_date").value(2023-12-12))
//                .andExpect(MockMvcResultMatchers.jsonPath("$.end_date").value(2023-12-24));
        mockMvc.perform(put("/api/reservation/{reservationId}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
////                        .content("{\"email\": \"modositom@gmail.com\", \"start_date\": \"2023-12-12\",\"end_date\": \"2023-12-24\"}")
                        .accept(MediaType.APPLICATION_JSON))
////                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.email").value("modositom@gmail.com"))
//                .andExpect(jsonPath("$.start_date").value("2023-12-12"))
//                .andExpect(jsonPath("$.end_date").value("2023-12-24"));
                .andExpect(jsonPath("$.email", is("modositom@gmail.com")))
                .andExpect(jsonPath("$.start_date", is("2023-12-12")))
                .andExpect(jsonPath("$.end_date", is("2023-12-24")));
    }

    private void saveTestReservation() {
        entityManager.createNativeQuery(
                        "INSERT INTO reservation (email, start_date, end_date) VALUES ('modositom@gmail.com', '2023-12-12', '2023-12-24'); ")
                .executeUpdate();
    }
}
