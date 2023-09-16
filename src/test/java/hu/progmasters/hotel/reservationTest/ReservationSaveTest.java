package hu.progmasters.hotel.reservationTest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.EntityManager;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class ReservationSaveTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @Test
    void saveReservationSuccessfulTest() throws Exception {
        saveTestReservations();
        String inputCommand = "{\n" +
                "    \"email\": \"testemailaddress@mail.hu\",\n" +
    @Autowired
    private EntityManager entityManager;

    @Test
    void saveReservationSuccessfulTest() throws Exception {
//        saveTestReservations();
        String inputCommand = "{\n" +
                "    \"email\": \"testemailaddress@mail.hu\",\n" +
                "    \"startDate\": \"2023-11-13\",\n" +
                "    \"endDate\": \"2023-11-23\",\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.email", is("testemailaddress@mail.hu")))
                .andExpect(jsonPath("$.startDate", is("2023-11-13")))
                .andExpect(jsonPath("$.endDate", is("2023-11-23")));
    }

    @Test
    void testEmailBlank() throws Exception {
        saveTestReservations();
        String inputCommand = "{\n" +
//                "    \"email\": \"\",\n" +
                "    \"startDate\": \"2023-11-13\",\n" +
                "    \"endDate\": \"2023-11-23\",\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.email", is("testemailaddress@mail.hu")))
                .andExpect(jsonPath("$.startDate", is("2023-11-13")))
                .andExpect(jsonPath("$.endDate", is("2023-11-23")));
    }

    @Test
    void testEmailBlank() throws Exception {
        String inputCommand = "{\n" +
//                "    \"email\": \"\",\n" +
                "    \"startDate\": \"2023-11-13\",\n" +
                "    \"endDate\": \"2023-11-23\",\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("email")))
                .andExpect(jsonPath("$[0].errorMessage", is("Must not be blank!")));
    }

    private void saveTestReservations() {
        entityManager.createNativeQuery(
                "INSERT INTO reservation (email, start_date, end_date) VALUES " +
                        "('myname@gmail.com', '2023-10-13', '2023-10-29'); ").executeUpdate();
//        entityManager.createNativeQuery(
//                "INSERT INTO reservation (email, start_date, end_date) VALUES " +
//                        "('example@email.com', '2023-11-01', '2023-11-11'); ").executeUpdate();
//        entityManager.createNativeQuery(
//
//                "INSERT INTO reservation (email, start_date, end_date) VALUES " +
//                        "('myemail@gmail.com', '2023-11-15', '2023-11-30'); ").executeUpdate();
//        entityManager.createNativeQuery(
//                "INSERT INTO reservation (email, start_date, end_date) VALUES " +
//                        "('otheremailaddress@gmail.com', '2023-12-03', '2023-12-18');").executeUpdate();
    }

}
