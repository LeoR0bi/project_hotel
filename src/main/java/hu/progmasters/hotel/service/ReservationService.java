package hu.progmasters.hotel.service;

import hu.progmasters.hotel.domain.Reservation;
import hu.progmasters.hotel.dto.ReservationCreateCommand;
import hu.progmasters.hotel.dto.ReservationInfo;
import hu.progmasters.hotel.exception.EndDayNotValidException;
import hu.progmasters.hotel.repository.ReservationRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDate;

@Service
@Transactional
public class ReservationService {

    private ReservationRepository reservationRepository;

    private ModelMapper modelMapper;

    public ReservationService(ReservationRepository reservationRepository, ModelMapper modelMapper) {
        this.reservationRepository = reservationRepository;
        this.modelMapper = modelMapper;
    }

    public ReservationInfo saveReservation(ReservationCreateCommand command) {
        LocalDate startDay = command.getStartDay();
        LocalDate endDay = command.getEndDay();
        ReservationInfo toReturn;
        if (startDay.isBefore(endDay)) {
            Reservation reservationToSave = modelMapper.map(command, Reservation.class);
            Reservation saved = reservationRepository.saveReservation(reservationToSave);
            toReturn = modelMapper.map(saved, ReservationInfo.class);
        } else {
            throw new EndDayNotValidException(endDay);
        }
        return toReturn;
    }
}
