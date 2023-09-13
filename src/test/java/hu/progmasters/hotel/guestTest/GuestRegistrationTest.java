package hu.progmasters.hotel.guestTest;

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
public class GuestRegistrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @Test
    void test_saveGuestSuccessful() throws Exception {
        String inputCommand = "{\n" +
                "   \"email\": \"jules.elise@email.hu\",\n" +
                "   \"password\": \"Pipi6_890\",\n" +
                "   \"first_name\": \"Jules\",\n" +
                "   \"last_name\": \"Elise\",\n" +
                "   \"phone_number\": \"+36301234567\",\n" +
                "   \"address\": \"Budapest\",\n" +
                "   \"birth_nate\": \"1989-06-16\"\n" +
                "}";

        mockMvc.perform(post("/api/guests/registration")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(inputCommand)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.email", is("jules.elise@email.hu")))
//                .andExpect(jsonPath("$.password", is("Pipi6_890")))
                .andExpect(jsonPath("$.firstName", is("Jules")))
                .andExpect(jsonPath("$.lastName", is("Elise")))
                .andExpect(jsonPath("$.phoneNumber", is("+36301234567")))
                .andExpect(jsonPath("$.address", is("Budapest")))
                .andExpect(jsonPath("$.birthDate", is("1989-06-16")));
    }

    @Test
    void test_EmailNotValid() throws Exception {
        String inputCommand = "{\n" +
                "   \"email\": \"     \",\n" +
                "   \"password\": \"Pipi6_890\",\n" +
                "   \"firstName\": \"Jules\",\n" +
                "   \"lastName\": \"Elise\",\n" +
                "   \"phoneNumber\": \"+36301234567\",\n" +
                "   \"address\": \"Budapest\",\n" +
                "   \"birthDate\": \"1989-06-16\"\n" +
                "}";

        mockMvc.perform(post("/api/guests/registration")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("email")))
                .andExpect(jsonPath("$[0].errorMessage", is("must be a well-formed email address")));
    }


    private void saveTestGuest() {
        entityManager.createNativeQuery(
                        "INSERT INTO guest (email, password, first_name, last_name, phone_number, address, birth_date) " +
                                "VALUES ('jules.elise@email.hu', 'Pipi6_890', 'Jules', 'Elise', '+36301234567', " +
                                "'Budapest', '1989-06-16'); ")
                .executeUpdate();
    }
}