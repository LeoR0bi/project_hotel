package hu.progmasters.hotel.service;

import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.domain.Reservation;
import hu.progmasters.hotel.domain.Room;
import hu.progmasters.hotel.dto.*;
import hu.progmasters.hotel.exception.GuestNotFoundException;
import hu.progmasters.hotel.exception.ReservationAlreadyPresentException;
import hu.progmasters.hotel.exception.ReservationNotFoundException;
import hu.progmasters.hotel.exception.RoomNotFoundException;
import hu.progmasters.hotel.repository.ReservationRepository;
import lombok.Data;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReservationService {
    private ModelMapper modelMapper;
    private RoomService roomService;
    private ReservationRepository reservationRepository;
    private EmailService emailService;
    private GuestService guestService;

    public ReservationService(ModelMapper modelMapper, RoomService roomService, ReservationRepository reservationRepository, EmailService emailService, GuestService guestService) {
        this.modelMapper = modelMapper;
        this.roomService = roomService;
        this.reservationRepository = reservationRepository;
        this.emailService = emailService;
        this.guestService = guestService;
    }

    public ReservationInfo update(Integer id, ReservationUpdateCommand command) {
        Reservation toUpdate = findReservationById(id);
        modelMapper.map(command, toUpdate);
        emailService.notifyUser(findReservationById(id).getEmail(), "Reservation has been update", "We updating your reservation: " + "\nEmail: " + command.getEmail() + "\nStart date: " + command.getStartDate() + "\nEnd date: " + command.getEndDate());
        return modelMapper.map(toUpdate, ReservationInfo.class);
    }

    public Reservation findReservationById(Integer id) {
        Optional<Reservation> reservationOptional = reservationRepository.findById(id);
        if (reservationOptional.isEmpty()) {
            throw new ReservationNotFoundException(id);
        }
        return reservationOptional.get();
    }

    public void deleteReservation(Integer id) {
        Reservation reservation = findReservationById(id);
        emailService.notifyUser(findReservationById(id).getEmail(), "Reservation has been deleted", "We sorry, that yours reservation deleted.");
        reservationRepository.delete(reservation);
    }

    public ReservationInfo saveReservation(ReservationCreateCommand command) {
        Guest guest = guestService.findGuestByEmail(command.getEmail());
        List<Room> needRooms=roomService.checkFreeRoom(command.getNumberOfPeople(), command.getNumberOfRequestedRooms());
        Reservation reservation=new Reservation();
        reservation.setEmail(command.getEmail());
        reservation.setStartDate(command.getStartDate());
        reservation.setEndDate(command.getEndDate());
        reservation.setNumberOfPeople(command.getNumberOfPeople());
        reservation.setNumberOfRequestedRooms(command.getNumberOfRequestedRooms());
        reservation.setRooms(needRooms);
        reservation.setGuest(guest);
        Reservation saved = reservationRepository.saveReservation(reservation);
        emailService.notifyUser(command.getEmail(), "We are waiting for you!", "We have accepted your reservation. Thank you for choosing us!" + "\nArrival: " + command.getStartDate());
        return modelMapper.map(saved, ReservationInfo.class);
    }

    private void checkReservation(List<RoomInfo> roomInfos, ReservationCreateCommand command) {
        for (RoomInfo info : roomInfos) {
            List<ReservationInfo> reservationsToRoom = info.getReservationInfos();
            for (ReservationInfo reservation : reservationsToRoom) {
                if (reservation.getEmail().equals(command.getEmail())
                        && reservation.getStartDate().equals(command.getStartDate())
                        && reservation.getEndDate().equals(command.getEndDate())) {
                    throw new ReservationAlreadyPresentException();
                }
            }
        }
    }

    public List<ReservationInfo> listAllReservations() {
        List<Reservation> reservations = reservationRepository.listAllReservations();
        List<ReservationInfo> reservationInfos = new ArrayList<>();
        for (Reservation reservation : reservations) {
            ReservationInfo reservationInfo = modelMapper.map(reservation, ReservationInfo.class);
            reservationInfos.add(reservationInfo);
        }
        return reservationInfos;
    }

    public List<ReservationDiary> listAllReservationsForDiary() {
        List<Reservation> reservations = reservationRepository.listAllReservations();
        List<ReservationDiary> reservationForDiary = new ArrayList<>();
        for (Reservation reservation : reservations) {
            ReservationDiary reservationDiary = modelMapper.map(reservation, ReservationDiary.class);
            reservationForDiary.add(reservationDiary);
        }
        return reservationForDiary;
    }
}
