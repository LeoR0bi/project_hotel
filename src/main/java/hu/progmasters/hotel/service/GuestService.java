package hu.progmasters.hotel.service;

import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.dto.GuestCreateCommand;
import hu.progmasters.hotel.dto.GuestInfoAfterRegistration;
import hu.progmasters.hotel.dto.GuestUpdateCommand;
import hu.progmasters.hotel.exception.GuestNotFoundException;
import hu.progmasters.hotel.repository.GuestRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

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

    public GuestInfoAfterRegistration saveGuest(GuestCreateCommand command) {
        Guest guestToSave = modelMapper.map(command, Guest.class);
        Guest savedGuest = guestRepository.save(guestToSave);
        emailService.notifyUser(command.getEmail(), "Registration is successful!", "Welcome to Hotel Coder!, Enjoy, life, relax!");
        return modelMapper.map(savedGuest, GuestInfoAfterRegistration.class);
    }

    public GuestInfoAfterRegistration updateGuestData(Integer guestID, GuestUpdateCommand command) {
        Guest guestToUpdate = findGuestById(guestID);
        modelMapper.map(command, guestToUpdate);
        return modelMapper.map(guestToUpdate, GuestInfoAfterRegistration.class);
    }

    public Guest findGuestById(Integer guestID) {
        Optional<Guest> guestOptional = guestRepository.findById(guestID);
        if (guestOptional.isEmpty()) {
            throw new GuestNotFoundException(guestID);
        }
        return guestOptional.get();
    }

    public void deleteGuest(Integer id) {
        Guest toUpdate = findGuestById(id);
        emailService.notifyUser(findGuestById(id).getEmail(), "Sorry, I miss you", "We are sorry, that your deleted account.");
        guestRepository.delete(toUpdate);
    }
}


