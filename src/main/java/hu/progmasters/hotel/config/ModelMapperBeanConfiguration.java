package hu.progmasters.hotel.config;

import hu.progmasters.hotel.dto.Converter.ReservationInfoConverter;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperBeanConfiguration {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.addConverter(new ReservationInfoConverter());
        return modelMapper;
    }
}
