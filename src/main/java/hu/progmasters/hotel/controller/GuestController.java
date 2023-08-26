package hu.progmasters.hotel.controller;

import hu.progmasters.hotel.dto.GuestCreateCommand;
import hu.progmasters.hotel.dto.GuestInfo;
import hu.progmasters.hotel.service.GuestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("api/guests")

public class GuestController {

    private static final Logger LOGGER = LoggerFactory.getLogger(GuestController.class);
    private GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @PostMapping
    public ResponseEntity<GuestInfo> saveGuestRegistration(@Valid @RequestBody GuestCreateCommand command) {
        LOGGER.info("HTTP POST /api/guests, command: " + command);
        GuestInfo saved = guestService.saveGuest(command);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
}
