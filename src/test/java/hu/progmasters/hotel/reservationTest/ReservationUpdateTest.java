package hu.progmasters.hotel.reservationTest;

import hu.progmasters.hotel.config.InitializeData;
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

import static org.hamcrest.Matchers.is;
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

    @MockBean
    private InitializeData initializeData;

    @Test
    void test_reservationNotExists() throws Exception {
        saveTestData();
        mockMvc.perform(put("/api/reservation/220")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\": \"bebe@fafa.hu\", \"startDate\": \"2023-12-12\",\"endDate\": \"2023-12-24\",\"numberOfPeople\": \"4\",\"numberOfRequestedRooms\": \"2\"}")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("reservationId")))
                .andExpect(jsonPath("$[0].errorMessage", is("Reservation not found by id: 220")));
    }

    @Test
    void test_reservationNotExistsWithOutContent() throws Exception {
        saveTestData();
        mockMvc.perform(put("/api/reservation/220")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void test_reservationWithOutId() throws Exception {
        saveTestData();
        mockMvc.perform(put("/api/reservation/")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isMethodNotAllowed());
    }

    @Test
    void test_updateReservation() throws Exception {
        saveTestData();
        mockMvc.perform(put("/api/reservation/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\": \"bebe@fafa.hu\", \"startDate\": \"2023-12-12\",\"endDate\": \"2023-12-24\",\"numberOfPeople\": \"4\",\"numberOfRequestedRooms\": \"2\"}")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email", is("bebe@fafa.hu")))
                .andExpect(jsonPath("$.startDate", is("2023-12-12")))
                .andExpect(jsonPath("$.endDate", is("2023-12-24")));
    }

    private void saveTestData() {
        entityManager.createNativeQuery(
                "INSERT INTO guest (email,password, enabled, activation, first_name, last_name, phone_number, address, birth_date) VALUES " +
                        "('bebe@fafa.hu', 'Xdstr345(', true, '', 'Bob', 'Hopkins', '+36308546248', '1183 Budapest','1982-10-13'); ").executeUpdate();

        entityManager.createNativeQuery(
                        "INSERT INTO reservation (email, start_date, end_date, number_of_people, number_of_requested_rooms) VALUES ('modositom@gmail.com', '2023-11-12', '2023-11-24', '4', '2'); ")
                .executeUpdate();
    }
}
