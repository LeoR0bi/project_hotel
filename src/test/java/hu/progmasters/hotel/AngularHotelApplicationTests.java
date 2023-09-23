package hu.progmasters.hotel;

import hu.progmasters.hotel.config.InitializeData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@SpringBootTest
public class AngularHotelApplicationTests {

    @MockBean
    private InitializeData initializeData;

    @Test
    public void contextLoads() {
    }
}
