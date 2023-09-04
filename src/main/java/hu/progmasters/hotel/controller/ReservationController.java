package hu.progmasters.hotel.controller;

import hu.progmasters.hotel.dto.ReservationCreateCommand;
import hu.progmasters.hotel.dto.ReservationInfo;
import hu.progmasters.hotel.dto.ReservationUpdateCommand;
import hu.progmasters.hotel.service.ReservationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/reservation")
@Slf4j
public class ReservationController {
    private ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping("/reservation")
    public ResponseEntity<ReservationInfo> saveReservation(@Valid @RequestBody ReservationCreateCommand command) {
        log.info("Http request, POST /api/reservation command: " + command.toString());
        ReservationInfo savedReseervation = reservationService.saveReservation(command);
        return new ResponseEntity<>(savedReseervation, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ReservationInfo>> listAllReservations() {
        log.info("Http request, GET /api/reservation List all reservations.");
        List<ReservationInfo> reservationInfoList = reservationService.listAllReservations();
        return new ResponseEntity<>(reservationInfoList, HttpStatus.OK);
    }

    @PutMapping("/{reservationId}")
    public ResponseEntity<ReservationInfo> update(@PathVariable("reservationId") Integer id,
                                                  @Valid @RequestBody ReservationUpdateCommand command) {
        log.info("Http request, PUT /api/reservation/{reservationId}" + command.toString() +
                " with variable: " + id);
        ReservationInfo updated = reservationService.update(id, command);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{reservationId}")
    public ResponseEntity<Void> delete(@PathVariable("reservationId") Integer id) {
        log.info("Http request, DELETE /api/reservation/{reservationId} with variable: " + id);
        reservationService.deleteReservation(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
