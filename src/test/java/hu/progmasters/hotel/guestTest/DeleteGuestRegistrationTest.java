package hu.progmasters.hotel.guestTest;


import hu.progmasters.hotel.config.InitializeData;
import hu.progmasters.hotel.domain.Guest;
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

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class DeleteGuestRegistrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;


    @Test
    void test_deleteSuccessful() throws Exception {
        saveTestRegistrationData();
        Guest guest = entityManager.find(Guest.class, 1);
        assertTrue(guest != null && !Objects.equals(guest.getId(), ""));
        mockMvc.perform(delete("/api/guests/delete/1")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
        assertNull(entityManager.find(Guest.class, 1));
    }


    private void saveTestRegistrationData() {
        entityManager.createNativeQuery(
                        "INSERT INTO guest (email, password, enabled, activation, first_name, last_name, phone_number, address, " +
                                "birth_date)" +
                                "VALUES ('jules.elise@email.hu', 'Pipi6_890', true, '', 'Jules', 'Elise', '+36301234567', " +
                                "'Budapest', '1989-06-16'); ")
                .executeUpdate();
        entityManager.createNativeQuery(
                        "INSERT INTO guest (email, password, enabled, activation, first_name, last_name, phone_number, address, " +
                                "birth_date) " +
                                "VALUES ('monica.geller.elise@email.hu', 'Monika_1234', true, '', 'Monica', 'Geller', " +
                                "'+36304326567', 'New York', '1982-01-16'); ")
                .executeUpdate();

    }

}
