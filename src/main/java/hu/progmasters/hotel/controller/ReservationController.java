package hu.progmasters.hotel.controller;

import com.lowagie.text.DocumentException;
import hu.progmasters.hotel.dto.*;
import hu.progmasters.hotel.service.ReservationPDFExporter;
import hu.progmasters.hotel.service.ReservationService;
import hu.progmasters.hotel.service.UserPDFExporter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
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
        ReservationInfo savedReservation = reservationService.saveReservation(command);
        return new ResponseEntity<>(savedReservation, HttpStatus.CREATED);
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
    @GetMapping("/export/pdf")
    public void exportToPDF(HttpServletResponse response) throws DocumentException, IOException {
        response.setContentType("application/pdf");
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());

        String headerKey = "Content-Disposition";
        String headerValue = "attachment; filename=users_" + currentDateTime + ".pdf";
        response.setHeader(headerKey, headerValue);

        List<ReservationDiary> listReservation = reservationService.listAllReservationsForDiary();

        ReservationPDFExporter exporter = new ReservationPDFExporter(listReservation);
        exporter.export(response);
    }

}
