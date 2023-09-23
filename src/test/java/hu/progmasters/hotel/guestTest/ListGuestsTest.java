package hu.progmasters.hotel.guestTest;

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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class ListGuestsTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;

    @Test
    void test_withEmptyList() throws Exception {
        mockMvc.perform(get("/api/guests/listGuests"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void test_listAllGuestsSuccessful() throws Exception {
        saveTestRegistrationData();
        mockMvc.perform(get("/api/guests/listGuests")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email", is("jules.elise@email.hu")))
                .andExpect(jsonPath("$[0].password", is("Pipi6_890")))
                .andExpect(jsonPath("$[0].enabled", is(true)))
                .andExpect(jsonPath("$[0].activation", is(" ")))
                .andExpect(jsonPath("$[0].firstName", is("Jules")))
                .andExpect(jsonPath("$[0].lastName", is("Elise")))
                .andExpect(jsonPath("$[0].phoneNumber", is("+36301234567")))
                .andExpect(jsonPath("$[0].address", is("Budapest")))
                .andExpect(jsonPath("$[0].birthDate", is("1989-06-16")))
                .andExpect(jsonPath("$[1].email", is("monica.geller@email.hu")))
                .andExpect(jsonPath("$[1].password", is("Monika_1234")))
                .andExpect(jsonPath("$[1].enabled", is(true)))
                .andExpect(jsonPath("$[1].activation", is(" ")))
                .andExpect(jsonPath("$[1].firstName", is("Monica")))
                .andExpect(jsonPath("$[1].lastName", is("Geller")))
                .andExpect(jsonPath("$[1].phoneNumber", is("+36304326567")))
                .andExpect(jsonPath("$[1].address", is("New York")))
                .andExpect(jsonPath("$[1].birthDate", is("1982-01-16")));
    }

    private void saveTestRegistrationData() {
        entityManager.createNativeQuery(
                        "INSERT INTO guest (email, password, enabled, activation,first_name, last_name, phone_number, address, birth_date) " +
                                "VALUES ('jules.elise@email.hu',  'Pipi6_890',true, ' ', 'Jules', 'Elise', '+36301234567', " +
                                "'Budapest', '1989-06-16'); ")
                .executeUpdate();
        entityManager.createNativeQuery(
                        "INSERT INTO guest (email, password, enabled, activation,first_name, last_name, phone_number, address, birth_date) " +
                                "VALUES ('monica.geller@email.hu', 'Monika_1234', true, ' ','Monica', 'Geller', '+36304326567', " +
                                "'New York', '1982-01-16'); ")
                .executeUpdate();
//        entityManager.createNativeQuery(
//                        "INSERT INTO guest (email, password, first_name, last_name, phone_number, address, birth_date) " +
//                                "VALUES ('rachel.green@email.hu', 'Ross!7773', 'Rachel', 'Green', '+36701876543', " +
//                                "'New York', '1983-02-16'); ")
//                .executeUpdate();
//        entityManager.createNativeQuery(
//                        "INSERT INTO reservation (email, password, first_name, last_name, phone_number, address, birth_date) " +
//                                "VALUES ('rossy.geller@gmail.com', '0012Mommy!', 'Ross', 'Geller', '+39805467893', " +
//                                "'London', '1079-12-03');")
//                .executeUpdate();
    }
}


