package hu.progmasters.hotel.roomTest;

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
public class UpdateRoomTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;

    @Test
    void testRoomUpdateSuccessful() throws Exception {
        saveTestRoomData();
        mockMvc.perform(put("/api/rooms/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"444\", \"numberOfBeds\": \"3\",\"pricePerNight\": \"42\"," +
                                "\"description\": \"No window\"}")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("444")))
                .andExpect(jsonPath("$.numberOfBeds", is(3)))
                .andExpect(jsonPath("$.pricePerNight", is(42)))
                .andExpect(jsonPath("$.description", is("No window")));
    }

    @Test
    void testUpdateFailsRoomNotExists() throws Exception {
        saveTestRoomData();
        mockMvc.perform(put("/api/rooms/update/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"444\", \"numberOfBeds\": \"3\",\"pricePerNight\": \"42\"," +
                                "\"description\": \"No window\"}")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("roomId")))
                .andExpect(jsonPath("$[0].errorMessage", is("Room not found with id: 5")));
    }

    private void saveTestRoomData() {
        entityManager.createNativeQuery(
                "INSERT INTO room (name, number_of_beds, price_per_night, description) VALUES " +
                        "('123', '2', '23', 'North window'); ").executeUpdate();
    }
}
