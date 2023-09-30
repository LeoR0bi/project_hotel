package hu.progmasters.hotel.employeeTest;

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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class ListEmployeesTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;

    @Test
    void test_withEmptyList() throws Exception {
        mockMvc.perform(get("/api/employees/listEmployees"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void test_listAllEmployeesSuccessful() throws Exception {
        saveTestRegistrationData();
        mockMvc.perform(get("/api/employees/listEmployees")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].email", is("emcsweeneye@weebly.com")))
                .andExpect(jsonPath("$[0].firstName", is("Evvy")))
                .andExpect(jsonPath("$[0].lastName", is("McSweeney")))
                .andExpect(jsonPath("$[0].phoneNumber", is("+36309875525")))
                .andExpect(jsonPath("$[0].birthDate", is("1984-08-28")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].email", is("blesekd@google.cn")))
                .andExpect(jsonPath("$[1].firstName", is("Benedetto")))
                .andExpect(jsonPath("$[1].lastName", is("Lesek")))
                .andExpect(jsonPath("$[1].phoneNumber", is("+36302675751")))
                .andExpect(jsonPath("$[1].birthDate", is("1984-08-28")));
    }

    private void saveTestRegistrationData() {
        entityManager.createNativeQuery(
                        "INSERT INTO employee (id, email, first_name, last_name, phone_number, birth_date)" +
                                " VALUES ('1','emcsweeneye@weebly.com', 'Evvy', 'McSweeney', '+36309875525', '1984-08-28'); ")
                .executeUpdate();
        entityManager.createNativeQuery(
                        "INSERT INTO employee (id, email, first_name, last_name, phone_number, birth_date)" +
                                "VALUES ('2', 'blesekd@google.cn', 'Benedetto', 'Lesek', '+36302675751', '1984-08-28'); ")
                .executeUpdate();

    }
}
