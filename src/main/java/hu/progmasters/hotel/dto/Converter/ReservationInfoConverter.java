package hu.progmasters.hotel.dto.Converter;

import hu.progmasters.hotel.domain.Reservation;
import hu.progmasters.hotel.domain.Room;
import hu.progmasters.hotel.dto.ReservationInfo;
import org.modelmapper.Converter;
import org.modelmapper.Converters;
import org.modelmapper.spi.MappingContext;

import java.util.ArrayList;
import java.util.List;

public class ReservationInfoConverter implements Converter<Reservation, ReservationInfo> {

    @Override
    public ReservationInfo convert(MappingContext<Reservation, ReservationInfo> mappingContext) {
        Reservation reservation = mappingContext.getSource();
        ReservationInfo reservationInfo = new ReservationInfo();
        reservationInfo.setId(reservation.getId());
        reservationInfo.setEmail(reservation.getEmail());
        reservationInfo.setStartDate(reservation.getStartDate());
        reservationInfo.setEndDate(reservation.getEndDate());
        List<Integer> roomIds = new ArrayList<>();
        for (Room room: reservation.getRooms()){
            roomIds.add(room.getId());
        }
        reservationInfo.setRoomIds(roomIds);
        return reservationInfo;
    }
}
