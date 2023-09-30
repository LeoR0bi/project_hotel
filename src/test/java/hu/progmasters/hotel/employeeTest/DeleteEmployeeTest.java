package hu.progmasters.hotel.employeeTest;


import hu.progmasters.hotel.config.InitializeData;
import hu.progmasters.hotel.domain.Employee;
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

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class DeleteEmployeeTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @MockBean
    private InitializeData initializeData;

    @Test
    void test_deleteSuccessful() throws Exception {
        saveTestRegistrationData();
        Employee employee = entityManager.find(Employee.class, 1);
        assertTrue(employee != null && !Objects.equals(employee.getId(), ""));
        mockMvc.perform(delete("/api/employees/delete/1")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
        assertNull(entityManager.find(Employee.class, 1));
    }

    @Test
    void test_deleteNotFindId() throws Exception {
        saveTestRegistrationData();
        Employee employee = entityManager.find(Employee.class, 3);
        mockMvc.perform(delete("/api/employees/delete/3")
                        .accept(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("employeeId")))
                .andExpect(jsonPath("$[0].errorMessage", is("no employee found with this id 3")));
    }

    private void saveTestRegistrationData() {
        entityManager.createNativeQuery(
                        "INSERT INTO employee (email, first_name, last_name, phone_number, birth_date)" +
                                " VALUES ('emcsweeneye@weebly.com', 'Evvy', 'McSweeney', '+36309875525', '1984-08-28'); ")
                .executeUpdate();
        entityManager.createNativeQuery(
                        "INSERT INTO employee (email, first_name, last_name, phone_number, birth_date)" +
                                "VALUES ('blesekd@google.cn', 'Benedetto', 'Lesek', '+36302675751', '1984-08-28'); ")
                .executeUpdate();

    }

}
