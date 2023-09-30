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

    @MockBean
    private InitializeData initializeData;

    @Test
    void saveReservationSuccessfulTest() throws Exception {
        saveTestGuestData();
        String inputCommand = "{\n" +
                "    \"email\": \"bobhope@gmail.com\",\n" +
                "    \"startDate\": \"2023-11-13\",\n" +
                "    \"endDate\": \"2023-11-23\",\n" +
                "    \"numberOfPeople\": \"4\",\n" +
                "    \"numberOfRequestedRooms\": \"2\"\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.email", is("bobhope@gmail.com")))
                .andExpect(jsonPath("$.startDate", is("2023-11-13")))
                .andExpect(jsonPath("$.endDate", is("2023-11-23")));
    }

    @Test
    void testEmailNull() throws Exception {
        String inputCommand = "{\n" +

                "    \"startDate\": \"2023-11-13\",\n" +
                "    \"endDate\": \"2023-11-23\",\n" +
                "    \"numberOfPeople\": \"4\",\n" +
                "    \"numberOfRequestedRooms\": \"2\"\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("email")))
                .andExpect(jsonPath("$[0].errorMessage", is("Must not be null!")));
    }

    @Test
    void testEmailSizeOverOneHundred() throws Exception {
        String inputCommand = "{\n" +
                "    \"email\": \"d0fgwqWRnmqdtiMhUspiY6tLhtprpErfd0fgwqWRnmqdtiMhUspiY6tLhtprpErfd0fgwqWRnmqdtiMhUspiY6tLhtprpErf@gmail.com\",\n" +
                "    \"startDate\": \"2023-11-13\",\n" +
                "    \"endDate\": \"2023-11-23\",\n" +
                "    \"numberOfPeople\": \"4\",\n" +
                "    \"numberOfRequestedRooms\": \"2\"\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("email")))
                .andExpect(jsonPath("$[0].errorMessage", is("Size must be under 100!")));
    }

    @Test
    void testIncorrectEmailPattern() throws Exception {
        String inputCommand = "{\n" +
                "    \"email\": \"incorrectEmailAddress.com\",\n" +
                "    \"startDate\": \"2023-11-13\",\n" +
                "    \"endDate\": \"2023-11-23\",\n" +
                "    \"numberOfPeople\": \"4\",\n" +
                "    \"numberOfRequestedRooms\": \"2\"\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("email")))
                .andExpect(jsonPath("$[0].errorMessage", is("Must be a well-formed email address!")));
    }

    @Test
    void testStartDateInThePast() throws Exception {
        String inputCommand = "{\n" +
                "    \"email\": \"testemailaddress@mail.hu\",\n" +
                "    \"startDate\": \"2022-11-13\",\n" +
                "    \"endDate\": \"2023-11-23\",\n" +
                "    \"numberOfPeople\": \"4\",\n" +
                "    \"numberOfRequestedRooms\": \"2\"\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("startDate")))
                .andExpect(jsonPath("$[0].errorMessage", is("Must be in the future!")));
    }

    @Test
    void testEndDateInThePast() throws Exception {
        String inputCommand = "{\n" +
                "    \"email\": \"testemailaddress@mail.hu\",\n" +
                "    \"startDate\": \"2023-11-13\",\n" +
                "    \"endDate\": \"2022-11-23\",\n" +
                "    \"numberOfPeople\": \"4\",\n" +
                "    \"numberOfRequestedRooms\": \"2\"\n" +
                "}";
        mockMvc.perform(post("/api/reservation")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("endDate")))
                .andExpect(jsonPath("$[0].errorMessage", is("Must be in the future!")));
    }

    private void saveTestGuestData() {
        entityManager.createNativeQuery(
                "INSERT INTO guest (email,password, enabled, activation, first_name, last_name, phone_number, address, birth_date) VALUES " +
                        "('bobhope@gmail.com', 'Xdstr345(', true, '', 'Bob', 'Hopkins', '+36308546248', '1183 Budapest','1982-10-13'); ").executeUpdate();
    }
}
