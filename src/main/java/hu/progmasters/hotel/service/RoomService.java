package hu.progmasters.hotel.service;

import hu.progmasters.hotel.domain.Room;
import hu.progmasters.hotel.dto.ReservationInfo;
import hu.progmasters.hotel.dto.RoomCreateCommand;
import hu.progmasters.hotel.dto.RoomInfo;
import hu.progmasters.hotel.exception.RoomNotFoundException;
import hu.progmasters.hotel.repository.RoomRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by szfilep.
 */
@Service
@Transactional
public class RoomService {


    private RoomRepository roomRepository;
    private ModelMapper modelMapper;

    public RoomService(RoomRepository roomRepository, ModelMapper modelMapper, ReservationService reservationService) {
        this.roomRepository = roomRepository;
        this.modelMapper = modelMapper;
    }

    public RoomInfo saveRoom(RoomCreateCommand roomCreateCommand) {
        Room toSave = modelMapper.map(roomCreateCommand, Room.class);
        Room saved = roomRepository.roomSave(toSave);
        return modelMapper.map(saved, RoomInfo.class);
    }

//    public List<RoomInfo> listRooms() {
//        List<Room> rooms = roomRepository.findAll();
//        List<RoomInfo> roomInfoList = new ArrayList<>();
//        for (Room room : rooms) {
//            RoomInfo roomInfo = modelMapper.map(room, RoomInfo.class);
//            List<ReservationInfo> reservationInfos = reservationService.listAllReservations().stream()
//                    .map(reservation -> modelMapper.map(reservation, ReservationInfo.class))
//                    .collect(Collectors.toList());
//            roomInfo.setReservationInfos(reservationInfos);
//            roomInfoList.add(roomInfo);
//        }
//        return roomInfoList;
//
//    }

    public void delete(Integer id) {
        Room toUpdate = findRoomById(id);
        roomRepository.delete(toUpdate);
    }

    public Room findRoomById(Integer id) {
        Optional<Room> roomOptional = roomRepository.findById(id);
        if (roomOptional.isEmpty()) {
            throw new RoomNotFoundException(id);
        }
        return roomOptional.get();
    }

    public RoomInfo findById(Integer id) {
        return modelMapper.map(findRoomById(id), RoomInfo.class);
    }

    public RoomInfo update(Integer id, RoomCreateCommand command) {
        Room toUpdate = findRoomById(id);
        modelMapper.map(command, toUpdate);
        return modelMapper.map(toUpdate, RoomInfo.class);
    }

    public List<Room> checkFreeRoom(int numberOfPeople, int numberOfRequestedRooms) {
        int numberNeedRoom = numberOfPeople / numberOfRequestedRooms;
        if (numberOfPeople % numberOfRequestedRooms != 0) {
            numberNeedRoom++;
        }
        List<Room> rooms = roomRepository.freeRooms(numberNeedRoom);
        for (Room room:rooms){
            room.setFree(false);
        }
        return rooms;

    }

}
