package hu.progmasters.hotel.controller;

import hu.progmasters.hotel.dto.RoomInfo;
import hu.progmasters.hotel.dto.RoomCreateCommand;
import hu.progmasters.hotel.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * Created by szfilep.
 */
@RestController
@RequestMapping("/api/rooms")
@Slf4j
public class RoomController {

    private RoomService roomService;

    @Autowired
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    @Operation(summary = "List all rooms with reservations")
    public ResponseEntity<List<RoomInfo>> findAll() {
        log.info("Http request, GET /api/rooms");
        List<RoomInfo> roomInfos = roomService.listRooms();
        return new ResponseEntity<>(roomInfos, HttpStatus.OK);
    }

    @GetMapping("/{roomId}")
    public ResponseEntity<RoomInfo> findById(@PathVariable("roomId") Integer id) {
        log.info("Http request, GET /api/room/{roomId} with variable: " + id);
        RoomInfo roomInfo = roomService.findById(id);
        return new ResponseEntity<>(roomInfo, HttpStatus.OK);
    }
    @DeleteMapping("/{roomId}")
    public ResponseEntity<Void> delete(@PathVariable("roomId") Integer id) {
        log.info("Http request, DELETE /api/room/{roomId} with variable: " + id);
        roomService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PostMapping
    @Operation(summary = "Save a room")
    @ApiResponse(responseCode = "201", description = "Room has been saved")
    public ResponseEntity<RoomInfo> save(@RequestBody @Valid RoomCreateCommand roomCreateCommand) {
        log.info("Http request, Post /api/rooms body: " + roomCreateCommand.toString());
        RoomInfo roomInfo = roomService.saveRoom(roomCreateCommand);
        return new ResponseEntity<>(roomInfo, HttpStatus.CREATED);
    }

}
