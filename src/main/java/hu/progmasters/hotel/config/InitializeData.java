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
    }
}
