package hu.progmasters.hotel.controller;

import com.lowagie.text.DocumentException;
import hu.progmasters.hotel.dto.*;
import hu.progmasters.hotel.service.GuestService;
import hu.progmasters.hotel.service.UserPDFExporter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("api/guests")
@Slf4j
@Tag(name = "Guest queries")
public class GuestController {

    private static final Logger LOGGER = LoggerFactory.getLogger(GuestController.class);

    private GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @PostMapping("/registration")
    @Operation(summary = "Save a guest in a hotel")
    @ApiResponse(responseCode = "201", description = "The guest has been saved")
    public ResponseEntity<GuestInfo> saveGuestRegistration(@Valid @RequestBody GuestCreateCommand command) {
        LOGGER.info("Http request, POST /api/guests/registration, command: " + command.toString());
        GuestInfo saveGuest = guestService.saveGuest(command);
        LOGGER.info("Guest has been successfully saved");
        return new ResponseEntity<>(saveGuest, HttpStatus.CREATED);
    }
    @Operation(summary = "Activation code")
    @ApiResponse(responseCode = "200", description = "Activation successful")
    @GetMapping("/activation/{activationCode}")
    public ResponseEntity<String> activate(@PathVariable("activationCode") String code) {
        String result = guestService.guestActivation(code);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/login")
//    @Secured({"ROLE_USER", "ROLE_ADMIN"})
    @Operation(summary = "Login the guest")
    @ApiResponse(responseCode = "200", description = "The login successful")
    public ResponseEntity<GuestInfo> login(@Valid @RequestBody GuestLoginCommand command) {
        LOGGER.info("Http request, POST /api/guests/login, body: " + command.toString());
//        AuthenticatedGuestLoginData guestDetails = guestService
        GuestInfo info = guestService.loginGuest(command);
        return new ResponseEntity<>(info, HttpStatus.OK);
    }

    @PutMapping("/update/{guestId}")
//    @Secured({"ROLE_USER", "ROLE_ADMIN"})
    @Operation(summary = "Update a guest's data")
    @ApiResponse(responseCode = "200", description = "Guest's data has been updated")
    public ResponseEntity<GuestInfo> modifyGuestData(@PathVariable("guestId") Integer guestID,
                                                     @Valid @RequestBody GuestUpdateCommand command) {
        LOGGER.info("Http request, PUT /api/guests/update/{guestId} update " + guestID +
                "with command: " + command.toString());
        GuestInfo updatedGuestData = guestService.updateGuestData(guestID, command);
        return new ResponseEntity<>(updatedGuestData, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{guestId}")
    @Operation(summary = "Delete a guest by id")
    @ApiResponse(responseCode = "200", description = "The guest has been deleted")
    public ResponseEntity<Void> deleteGuestById(@PathVariable("guestId") Integer guestId) {
        LOGGER.info("Http request, DELETE /api/guests/delete, delete guest: {}", guestId);
        guestService.deleteGuest(guestId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/listGuests")
//    @Secured({"ROLE_ADMIN"})
    @Operation(summary = "List all guest")
    @ApiResponse(responseCode = "200", description = "Guests have been listed")
    public ResponseEntity<List<GuestInfo>> listAllGuests() {
        LOGGER.info("Http request, GET /api/guests/listGuests");
        List<GuestInfo> guestInfos = guestService.listGuests();
        return new ResponseEntity<>(guestInfos, HttpStatus.OK);
    }

    @GetMapping("/export/pdf")
    @Operation(summary = "A PDF that lists all the guests")
    @ApiResponse(responseCode = "200", description = "The PDF has been created")
    public void exportToPDF(HttpServletResponse response) throws DocumentException, IOException {
        response.setContentType("application/pdf");
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());

        String headerKey = "Content-Disposition";
        String headerValue = "attachment; filename=users_" + currentDateTime + ".pdf";
        response.setHeader(headerKey, headerValue);

        List<GuestInfo> listUsers = guestService.listGuests();

        UserPDFExporter exporter = new UserPDFExporter(listUsers);
        exporter.export(response);
    }
}
