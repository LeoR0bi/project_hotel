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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional

public class ListAllReservationsTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;

    @Test
    void testWithEmptyReservationsList() throws Exception {
        mockMvc.perform(get("/api/reservation"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testListAllReservationsSuccessful() throws Exception {
        saveTestReservationData();
        mockMvc.perform(get("/api/reservation")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email", is("myname@gmail.com")))
                .andExpect(jsonPath("$[1].email", is("example@email.com")))
                .andExpect(jsonPath("$[2].email", is("myemail@gmail.com")))
                .andExpect(jsonPath("$[3].email", is("otheremailaddress@gmail.com")));
    }

    private void saveTestReservationData() {
        entityManager.createNativeQuery(
                "INSERT INTO reservation (email, start_date, end_date) VALUES " +
                        "('myname@gmail.com', '2023-10-13', '2023-10-29'); ").executeUpdate();
        entityManager.createNativeQuery(
                "INSERT INTO reservation (email, start_date, end_date) VALUES " +
                        "('example@email.com', '2023-11-01', '2023-11-11'); ").executeUpdate();
        entityManager.createNativeQuery(

                "INSERT INTO reservation (email, start_date, end_date) VALUES " +
                        "('myemail@gmail.com', '2023-11-15', '2023-11-30'); ").executeUpdate();
        entityManager.createNativeQuery(
                "INSERT INTO reservation (email, start_date, end_date) VALUES " +
                        "('otheremailaddress@gmail.com', '2023-12-03', '2023-12-18');").executeUpdate();
    }
}
