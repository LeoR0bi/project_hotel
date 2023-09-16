package hu.progmasters.hotel.service;

import hu.progmasters.hotel.controller.GuestController;
import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.dto.GuestCreateCommand;
import hu.progmasters.hotel.dto.GuestInfo;
import hu.progmasters.hotel.dto.GuestLoginCommand;
import hu.progmasters.hotel.dto.GuestUpdateCommand;
import hu.progmasters.hotel.exception.EmailAddressAlreadyExistsException;
import hu.progmasters.hotel.exception.GuestNotFoundByEmailException;
import hu.progmasters.hotel.exception.GuestNotFoundByIdException;
import hu.progmasters.hotel.repository.GuestRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class GuestService {
    private GuestRepository guestRepository;
    private ModelMapper modelMapper;
    private EmailService emailService;
    public GuestService(GuestRepository guestRepository, ModelMapper modelMapper, EmailService emailService) {
        this.guestRepository = guestRepository;
        this.modelMapper = modelMapper;
        this.emailService = emailService;
    }

    public GuestInfo saveGuest(GuestCreateCommand command) {
        Optional<Guest> registrationEmail = guestRepository.findByEmail(command.getEmail());
        boolean isEmailAlreadyExists = registrationEmail.equals(command.getEmail());
        if (registrationEmail.isPresent()) {
            throw new EmailAddressAlreadyExistsException(command.getEmail());
        } else {
            Guest guestToSave = modelMapper.map(command, Guest.class);
            Guest savedGuest = guestRepository.save(guestToSave);
            emailService.notifyUser(command.getEmail(), "Registered guest", "Congratulation! Your registration was successful!" + command.getFirstName() + "! Your registration was successful!");
            return modelMapper.map(savedGuest, GuestInfo.class);
        }
    }

    private List<Guest> getGuestList() {
        return guestRepository.getAllGuests();
//        }
    }

    public GuestInfo updateGuestData(Integer guestID, GuestUpdateCommand command) {
        Guest guestToUpdate = findGuestById(guestID);
        modelMapper.map(command, guestToUpdate);
        return modelMapper.map(guestToUpdate, GuestInfo.class);
    }

    public Guest findGuestById(Integer guestID) {
        Optional<Guest> guestOptional = guestRepository.findById(guestID);
        if (guestOptional.isEmpty()) {
            throw new GuestNotFoundByIdException(guestID);
        }
        return guestOptional.get();
    }

    public void deleteGuest(Integer id) {
        Guest toUpdate = findGuestById(id);
        emailService.notifyUser(findGuestById(id).getEmail(), "Sorry, I miss you", "We are sorry, that your deleted account.");
        guestRepository.delete(toUpdate);
    }

    public GuestInfo loginGuest(GuestLoginCommand command) {
        Guest toLogin = findGuestByEmail(command.getEmail());
        return modelMapper.map(toLogin, GuestInfo.class);
    }

    private Guest findGuestByEmail(String email) {

        Optional<Guest> guestOptional = guestRepository.findByEmail(email);
        if (guestOptional.isEmpty()) {
            throw new GuestNotFoundByEmailException(email);
        }
        return guestOptional.get();

    }

    public List<GuestInfo> listGuests() {
        return guestRepository.getAllGuests().stream()
                .map(guest -> modelMapper.map(guest, GuestInfo.class))
                .collect(Collectors.toList());
    }
}
