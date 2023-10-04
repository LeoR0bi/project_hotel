package hu.progmasters.hotel.service;

import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.domain.Reservation;
import hu.progmasters.hotel.domain.Room;
import hu.progmasters.hotel.dto.ReservationCreateCommand;
import hu.progmasters.hotel.dto.ReservationDiary;
import hu.progmasters.hotel.dto.ReservationInfo;
import hu.progmasters.hotel.dto.ReservationUpdateCommand;
import hu.progmasters.hotel.exception.ReservationNotFoundException;
import hu.progmasters.hotel.repository.ReservationRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@Slf4j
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
        Guest guest = guestService.findGuestByEmail(command.getEmail());
        int price=0;
        Reservation toUpdate = findReservationById(id);
        if (toUpdate.getNumberOfRequestedRooms() < command.getNumberOfRequestedRooms() || toUpdate.getNumberOfRequestedRooms() > command.getNumberOfRequestedRooms()) {
            for (Room room : toUpdate.getRooms()) {
                roomService.changeFreeRoom(room.getId());
            }
            List<Room> needRooms = roomService.checkFreeRoom(command.getNumberOfRequestedRooms());
            for (Room room1 : needRooms) {
                room1.setReservation(toUpdate);
                price+=room1.getPricePerNight()*dayCalculator(command.getStartDate(),command.getEndDate());
            }
            toUpdate.setRooms(needRooms);
        }
        modelMapper.map(command, toUpdate);
        emailService.notifyUser(findReservationById(id).getEmail(), "Reservation has been update",

                "Dear " + guest.getLastName() +"," + "\nWe are update your reservation. We waiting for you.  Please, if you have any question, contact us at one of our contact points."+"\nEmail: " + command.getEmail() + "\nStart date: " + command.getStartDate() + "\nEnd date: " + command.getEndDate() + "\nRequest room: " + command.getNumberOfRequestedRooms()+"\nRoom price: "+ price +",-Ft"+ "\nBest regards, \nHotel Coder Team");
        log.info("Reservation is update.");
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
        emailService.notifyUser(findReservationById(id).getEmail(), "Reservation has been deleted", "Dear Guest, \nWe sorry, that yours reservation deleted."+ "\nBest regards, \nHotel Coder Team");
        log.info("Reservation is delete.");
        reservationRepository.delete(reservation);
    }
        public int dayCalculator(LocalDate startDate, LocalDate endDate){
            int dayNumber = (int) ChronoUnit.DAYS.between(startDate, endDate);
            return dayNumber;
        }
    public ReservationInfo saveReservation(ReservationCreateCommand command) {
        Guest guest = guestService.findGuestByEmail(command.getEmail());
        List<Room> needRooms = roomService.checkFreeRoom(command.getNumberOfRequestedRooms());
        Reservation reservation = new Reservation();
        int price = 0;
        for (Room room : needRooms) {
            room.setReservation(reservation);
            price+=room.getPricePerNight()*dayCalculator(command.getStartDate(),command.getEndDate());
        }
        reservation.setEmail(command.getEmail());
        reservation.setStartDate(command.getStartDate());
        reservation.setEndDate(command.getEndDate());
        reservation.setNumberOfPeople(command.getNumberOfPeople());
        reservation.setNumberOfRequestedRooms(command.getNumberOfRequestedRooms());
        reservation.setRooms(needRooms);
        reservation.setGuest(guest);
        Reservation saved = reservationRepository.saveReservation(reservation);
        emailService.notifyUser(command.getEmail(), "We are waiting for you!", "Dear " + guest.getLastName() +","+"\nWe have accepted your reservation. Thank you for choosing us! \nPlease, if you have any question, contact us at one of our contact points." + "\nArrival: " + command.getStartDate()+"\nRoom price: "+ price+",-Ft"+ "\nBest regards, \nHotel Coder Team");
        log.info("Reservation save successful.");
        return modelMapper.map(saved, ReservationInfo.class);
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
