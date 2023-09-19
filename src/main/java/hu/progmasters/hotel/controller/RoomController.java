package hu.progmasters.hotel.controller;

import hu.progmasters.hotel.dto.ReservationInfo;
import hu.progmasters.hotel.dto.ReservationUpdateCommand;
import hu.progmasters.hotel.dto.RoomInfo;
import hu.progmasters.hotel.dto.RoomCreateCommand;
import hu.progmasters.hotel.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/api/rooms")
@Slf4j
@Tag(name ="Room queries")
public class RoomController {

    private RoomService roomService;

    @Autowired
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    @Operation(summary = "List all rooms with reservations")
    @ApiResponse(responseCode = "200", description = "The rooms have been listed")
    public ResponseEntity<List<RoomInfo>> findAll() {
        log.info("Http request, GET /api/rooms");
        List<RoomInfo> roomInfos = roomService.listRooms();
        return new ResponseEntity<>(roomInfos, HttpStatus.OK);
    }

    @GetMapping("/{roomId}")
    @Operation(summary = "Find a room by id")
    @ApiResponse(responseCode = "200", description = "The room has been found")
    public ResponseEntity<RoomInfo> findById(@PathVariable("roomId") Integer id) {
        log.info("Http request, GET /api/room/{roomId} with variable: " + id);
        RoomInfo roomInfo = roomService.findById(id);
        return new ResponseEntity<>(roomInfo, HttpStatus.OK);
    }
    @DeleteMapping("/{roomId}")
    @Operation(summary = "Delete a room by id")
    @ApiResponse(responseCode = "200", description = "The room has been deleted")
    public ResponseEntity<Void> delete(@PathVariable("roomId") Integer id) {
        log.info("Http request, DELETE /api/room/{roomId} with variable: " + id);
        roomService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PostMapping
    @Operation(summary = "Save a room")
    @ApiResponse(responseCode = "201", description = "The room has been saved")
    public ResponseEntity<RoomInfo> save(@RequestBody @Valid RoomCreateCommand roomCreateCommand) {
        log.info("Http request, Post /api/rooms body: " + roomCreateCommand.toString());
        RoomInfo roomInfo = roomService.saveRoom(roomCreateCommand);
        return new ResponseEntity<>(roomInfo, HttpStatus.CREATED);
    }
    @PutMapping("/update/{roomId}")
    @Operation(summary = "Update a room by id")
    @ApiResponse(responseCode = "200", description = "The room has been updated")
    public ResponseEntity<RoomInfo> update(@PathVariable("roomId") Integer id,
                                           @Valid @RequestBody RoomCreateCommand command) {
        log.info("Http request, Put /api/room/{roomId}" + command.toString() + "with variable: " + id);
        RoomInfo roomInfo = roomService.update(id, command);
        return new ResponseEntity<>(roomInfo, HttpStatus.OK);
    }
}
