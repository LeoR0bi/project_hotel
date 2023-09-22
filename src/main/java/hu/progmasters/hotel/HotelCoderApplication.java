package hu.progmasters.hotel;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
//public class HotelCoderApplication implements CommandLineRunner{
public class HotelCoderApplication {

    public static void main(String[] args) {
        SpringApplication.run(HotelCoderApplication.class, args);
    }
//    @Override
//    public void run(String[] args) {
//        log.info("Application is running...");
//    }
//
//    private static final Logger log = LoggerFactory.getLogger(HotelCoderApplication.class);

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper;
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hotel Coder Team")
                        .version("1.0.1")
                        .description("This is a Hotel reservation application"));
    }
}
