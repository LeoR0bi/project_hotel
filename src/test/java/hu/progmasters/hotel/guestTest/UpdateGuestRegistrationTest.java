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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class UpdateGuestRegistrationTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;

    @Test
    void testGuestUpdateSuccessful() throws Exception {
        saveTestGuestData();
        mockMvc.perform(put("/api/guests/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"password\": \"Abcd123456!\"," +
                                "\"firstName\": \"Francis\", \"lastName\": \"Drake\",\"phoneNumber\": \"+36304567892\"," +
                                "\"address\": \"E17AX London\"}")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.password", is("Abcd123456!")))
                .andExpect(jsonPath("$.firstName", is("Francis")))
                .andExpect(jsonPath("$.lastName", is("Drake")))
                .andExpect(jsonPath("$.phoneNumber", is("+36304567892")))
                .andExpect(jsonPath("$.address", is("E17AX London")));
    }

    @Test
    void testUpdateFailsGuestNotExists() throws Exception {
        saveTestGuestData();
        mockMvc.perform(put("/api/guests/update/4")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"password\": \"Abcd123456!\"," +
                                "\"firstName\": \"Francis\", \"lastName\": \"Drake\",\"phoneNumber\": \"+36304567892\"," +
                                "\"address\": \"E17AX London\"}")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("guestId")))
                .andExpect(jsonPath("$[0].errorMessage", is("no guest found with id: 4")));
    }

    private void saveTestGuestData() {
        entityManager.createNativeQuery(
                "INSERT INTO guest (email,password, enabled, activation, first_name, last_name, phone_number, address, birth_date) VALUES " +
                        "('bobhope@gmail.com', 'Xdstr345(', true, '', 'Bob', 'Hopkins', '+36308546248', '1183 Budapest','1982-10-13'); ").executeUpdate();
    }
}
