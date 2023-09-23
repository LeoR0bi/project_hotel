package hu.progmasters.hotel.roomTest;

import hu.progmasters.hotel.config.InitializeData;
import hu.progmasters.hotel.domain.Room;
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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class DeleteRoomTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;


    @Test
    void testRoomNotExists() throws Exception {
        saveTestRoomData();
        mockMvc.perform(delete("/api/rooms/2")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("roomId")))
                .andExpect(jsonPath("$[0].errorMessage", is("Room not found with id: 2")));
    }

    @Test
    void testRoomDeleteSuccessful() throws Exception {
        saveTestRoomData();
        Room room = entityManager.find(Room.class, 1);
        assertNotNull(room);
        mockMvc.perform(delete("/api/rooms/1")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
        assertNull(entityManager.find(Room.class, 1));
    }

    private void saveTestRoomData() {
        entityManager.createNativeQuery(
                "INSERT INTO room (name, number_of_beds, price_per_night, description) VALUES " +
                        "('123', '2', '23', 'North window'); ").executeUpdate();
    }
}
