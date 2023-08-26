package hu.progmasters.hotel.service;

import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.dto.GuestCreateCommand;
import hu.progmasters.hotel.dto.GuestInfo;
import hu.progmasters.hotel.repository.GuestRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class GuestService {

    private GuestRepository guestRepository;
    private ModelMapper modelMapper;

    public GuestService(GuestRepository guestRepository, ModelMapper modelMapper) {
        this.guestRepository = guestRepository;
        this.modelMapper = modelMapper;
    }

    public GuestInfo saveGuest(GuestCreateCommand command) {
        Guest guestToSave = modelMapper.map(command, Guest.class);
        Guest savedGuest = guestRepository.save(guestToSave);
        return modelMapper.map(savedGuest, GuestInfo.class);
    }
}
