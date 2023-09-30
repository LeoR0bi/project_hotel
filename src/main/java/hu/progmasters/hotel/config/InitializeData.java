package hu.progmasters.hotel.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
public class InitializeData {
    @Autowired
    private DataSource dataSource;

    @EventListener(ApplicationReadyEvent.class)
    public void loadData() {
        ResourceDatabasePopulator resourceDatabaseRoom = new ResourceDatabasePopulator(false, false, "UTF-8", new ClassPathResource("room_create_data.sql"));
        resourceDatabaseRoom.execute(dataSource);
        ResourceDatabasePopulator resourceDatabaseGuest = new ResourceDatabasePopulator(false, false, "UTF-8", new ClassPathResource("guest_create_data.sql"));
        resourceDatabaseGuest.execute(dataSource);
        ResourceDatabasePopulator resourceDatabaseEmployee = new ResourceDatabasePopulator(false, false, "UTF-8", new ClassPathResource("employee_create_data.sql"));
        resourceDatabaseEmployee.execute(dataSource);
        ResourceDatabasePopulator resourceDatabaseRoomImageUrl = new ResourceDatabasePopulator(false, false, "UTF-8", new ClassPathResource("roomImageUrl_create_data.sql"));
        resourceDatabaseRoomImageUrl.execute(dataSource);
        ResourceDatabasePopulator resourceDatabaseHotelImageUrl = new ResourceDatabasePopulator(false, false, "UTF-8", new ClassPathResource("hotelImageUrl_create_data.sql"));
        resourceDatabaseHotelImageUrl.execute(dataSource);
    }
}
