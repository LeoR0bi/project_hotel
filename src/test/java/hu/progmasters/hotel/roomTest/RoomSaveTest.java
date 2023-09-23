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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class RoomSaveTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;

    @Test
    void test_saveSuccessful() throws Exception {
        saveTestReservation();
        String inputCommand = "{\n" +
                "    \"name\": \"333\",\n" +
                "    \"numberOfBeds\": 3,\n" +
                "    \"pricePerNight\": 30000,\n" +
                "    \"description\": \"ajándék aqua park belépő\",\n" +
                "    \"pricePerNight\": 30000\n" +
                "}";

        mockMvc.perform(post("/api/rooms")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("333")))
                .andExpect(jsonPath("$.numberOfBeds", is(3)))
                .andExpect(jsonPath("$.pricePerNight", is(30000)))
                .andExpect(jsonPath("$.description", is("ajándék aqua park belépő")));
//                .andExpect(jsonPath("$.reservationInfos", is(1)));
    }

    private void saveTestReservation() {
        entityManager.createNativeQuery(
                        "INSERT INTO reservation (email, start_date, end_date) VALUES ('probafoglalas@gmail.com', '2023-11-15', '2023-11-19'); ")
                .executeUpdate();
    }

}
