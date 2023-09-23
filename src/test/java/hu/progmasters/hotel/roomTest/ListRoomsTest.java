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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class ListRoomsTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;

    @Test
    void testWithEmptyRoomList() throws Exception {
        mockMvc.perform(get("/api/rooms"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testListAllReservationsSuccessful() throws Exception {
        saveTestRoomData();
        mockMvc.perform(get("/api/rooms")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name", is("123")))
                .andExpect(jsonPath("$[1].name", is("223")))
                .andExpect(jsonPath("$[2].name", is("334")))
                .andExpect(jsonPath("$[3].name", is("335")));
    }

    private void saveTestRoomData() {
        entityManager.createNativeQuery(
                "INSERT INTO room (name, number_of_beds, price_per_night, description) VALUES " +
                        "('123', '2', '23', 'North window'); ").executeUpdate();
        entityManager.createNativeQuery(
                "INSERT INTO room (name, number_of_beds, price_per_night, description) VALUES " +
                        "('223', '3', '42', 'South window'); ").executeUpdate();
        entityManager.createNativeQuery(

                "INSERT INTO room (name, number_of_beds, price_per_night, description) VALUES " +
                        "('334', '1', '15', 'East window'); ").executeUpdate();
        entityManager.createNativeQuery(
                "INSERT INTO room (name, number_of_beds, price_per_night, description) VALUES " +
                        "('335', '4', '56', 'West window');").executeUpdate();
    }
}
