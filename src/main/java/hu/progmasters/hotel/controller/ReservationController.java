package hu.progmasters.hotel.controller;

import hu.progmasters.hotel.dto.ReservationInfo;
import hu.progmasters.hotel.dto.ReservationUpdate;
import hu.progmasters.hotel.service.ReservationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/reservation")
@Slf4j
public class ReservationController {
    private ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PutMapping("/{reservationId}")
    public ResponseEntity<ReservationInfo> update(@PathVariable("reservationId") Long id,
                                                  @Valid @RequestBody ReservationUpdate command) {
        log.info("Http request, PUT /api/reservation/{reservationId}" + command.toString() +
                " with variable: " + id);
        ReservationInfo updated = reservationService.update(id, command);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
    @DeleteMapping("/{reservationId}")
    public ResponseEntity<Void> delete(@PathVariable("reservationId") Long id) {
        log.info("Http request, DELETE /api/reservation/{reservationId} with variable: " + id);
        reservationService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
