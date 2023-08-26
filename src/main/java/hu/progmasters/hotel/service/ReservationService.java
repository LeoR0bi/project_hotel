package hu.progmasters.hotel.service;

import hu.progmasters.hotel.domain.Reservation;
import hu.progmasters.hotel.dto.ReservationInfo;
import hu.progmasters.hotel.dto.ReservationUpdate;
import hu.progmasters.hotel.exception.ReservationNotFoundException;
import hu.progmasters.hotel.repository.ReservationRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class ReservationService {
    private ModelMapper modelMapper;
    private ReservationRepository reservationRepository;

    public ReservationService(ModelMapper modelMapper, ReservationRepository reservationRepository) {
        this.modelMapper = modelMapper;
        this.reservationRepository = reservationRepository;
    }

    public ReservationInfo update(Long id, ReservationUpdate command) {
        Reservation toUpdate = findReservationById(id);
        modelMapper.map(command, toUpdate);
        return modelMapper.map(toUpdate, ReservationInfo.class);
    }

    public Reservation findReservationById(Long id) {
        Optional<Reservation> reservationOptional = reservationRepository.findById(id);
        if (reservationOptional.isEmpty()) {
            throw new ReservationNotFoundException(id);
        }
        return reservationOptional.get();
    }

    public void delete(Long id) {
        Reservation reservation=findReservationById(id);
        reservationRepository.delete(reservation);
    }
}
