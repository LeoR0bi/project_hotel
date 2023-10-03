package hu.progmasters.hotel.config;

import com.cloudinary.Cloudinary;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfiguration {

    private final String CLOUD_NAME = "doxfbzbgr";
    private final String API_KEY = "318441154271859";
    private final String API_SECRET = "O6Lx3VAXZ8NUZpEonNVDkD07JtM";

    @Bean
    public Cloudinary cloudinary() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", CLOUD_NAME);
        config.put("api_key", API_KEY);
        config.put("api_secret", API_SECRET);
//        config.put("secure", true);

        return new Cloudinary(config);
    }
}

