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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Transactional
public class EmployeeRegistrationTest {

    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private InitializeData initializeData;
    @Autowired
    private EntityManager entityManager;

//    @Test
//    void test_saveEmployeeSuccessful() throws Exception {
//        String inputCommand = "{\n" +
//                "   \"email\": \"employee1@email.hu\",\n" +
//                "   \"password\": \"Qwerty_12\",\n" +
//                "   \"firstName\": \"First\",\n" +
//                "   \"lastName\": \"Employee\",\n" +
//                "   \"phoneNumber\": \"+36301234567\",\n" +
//                "   \"birthDate\": \"1989-06-16\"\n" +
//                "}";
//
//        mockMvc.perform(post("/api/employees/registration")
//                        .contentType(MediaType.APPLICATION_JSON_VALUE)
//                        .content(inputCommand)
//                        .accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.id", is(1)));
////                .andExpect(jsonPath("$.email", is("employee1@email.hu")))
////                .andExpect(jsonPath("$.firstName", is("First")))
////                .andExpect(jsonPath("$.lastName", is("Employee")))
////                .andExpect(jsonPath("$.phoneNumber", is("+36301234567")))
////                .andExpect(jsonPath("$.birthDate", is("1989-06-16")));
//    }

    @Test
    void test_EmailNotValid() throws Exception {
        String inputCommand = "{\n" +
                "   \"email\": \"     \",\n" +
                "   \"password\": \"Qwerty_12\",\n" +
                "   \"firstName\": \"First\",\n" +
                "   \"lastName\": \"Employee\",\n" +
                "   \"phoneNumber\": \"+36301234567\",\n" +
                "   \"birthDate\": \"1989-06-16\"\n" +
                "}";

        mockMvc.perform(post("/api/employees/registration")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("email")))
                .andExpect(jsonPath("$[0].errorMessage", is("must be a well-formed email address")));
    }
}
