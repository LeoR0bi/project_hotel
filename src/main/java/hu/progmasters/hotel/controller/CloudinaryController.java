package hu.progmasters.hotel.controller;

import hu.progmasters.hotel.service.CloudinaryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cloudinary")
@Slf4j
public class CloudinaryController {


    private CloudinaryService cloudinaryService;

    public CloudinaryController(CloudinaryService cloudinaryService) {
        this.cloudinaryService = cloudinaryService;
    }

    //TODO honlapról másolt
//    cloudinary.uploader().upload(new File("https://upload.wikimedia.org/wikipedia/commons/a/ae/Olympic_flag.jpg"),
//  ObjectUtils.asMap("public_id", "olympic_flag"));

}
