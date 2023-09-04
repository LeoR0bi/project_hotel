package hu.progmasters.hotel.controller;

import hu.progmasters.hotel.dto.GuestCreateCommand;
import hu.progmasters.hotel.dto.GuestInfoAfterRegistration;
import hu.progmasters.hotel.dto.GuestUpdateCommand;
import hu.progmasters.hotel.service.GuestService;
import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("api/guests")
@Slf4j
public class GuestController {

    private static final Logger LOGGER = LoggerFactory.getLogger(GuestController.class);

    private GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @PostMapping("/registration")
    public ResponseEntity<GuestInfoAfterRegistration> saveGuestRegistration(@Valid @RequestBody GuestCreateCommand command) {
        LOGGER.info("HTTP POST /api/guests, command: " + command.toString());
        GuestInfoAfterRegistration saved = guestService.saveGuest(command);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

//    @GetMapping("sign_in")
//    public ResponseEntity<GuestInfoAfterRegistration> signIn(@Valid @RequestBody String email, String password) {
//
//    }

    @PutMapping("/update/{guestId}")
    public ResponseEntity<GuestInfoAfterRegistration> modifyGuestData(@PathVariable("guestId") Integer guestID,
                                                                      @Valid @RequestBody GuestUpdateCommand command) {
        LOGGER.info("Http request, PUT /api/guests/update/{guestId} update " + guestID + " data with: " + command);
        GuestInfoAfterRegistration updatedGuestData = guestService.updateGuestData(guestID, command);
        return new ResponseEntity<>(updatedGuestData, HttpStatus.OK);
    }

    @DeleteMapping("/{guestId}")
    public ResponseEntity<Void> deleteGuestById(@PathVariable("guestId") Integer guestId) {
        LOGGER.info("HTTP DELETE /api/guests, delete guest: {}", guestId);
        guestService.deleteGuest(guestId);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
