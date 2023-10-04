package hu.progmasters.hotel.service;

import hu.progmasters.hotel.config.UserRole;
import hu.progmasters.hotel.domain.Guest;
import hu.progmasters.hotel.dto.GuestCreateCommand;
import hu.progmasters.hotel.dto.GuestInfo;
import hu.progmasters.hotel.dto.GuestLoginCommand;
import hu.progmasters.hotel.dto.GuestUpdateCommand;
import hu.progmasters.hotel.exception.EmailAddressAlreadyExistsException;
import hu.progmasters.hotel.exception.GuestNotFoundByEmailException;
import hu.progmasters.hotel.exception.GuestNotFoundByIdException;
import hu.progmasters.hotel.exception.WrongPasswordException;
import hu.progmasters.hotel.repository.GuestRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class GuestService {
    private GuestRepository guestRepository;
    private ModelMapper modelMapper;
    private EmailService emailService;
    private PasswordEncoder passwordEncoder;

    public GuestService(GuestRepository guestRepository, ModelMapper modelMapper, EmailService emailService,
                        PasswordEncoder passwordEncoder) {
        this.guestRepository = guestRepository;
        this.modelMapper = modelMapper;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    public GuestInfo saveGuest(GuestCreateCommand command) {
        Optional<Guest> registrationEmail = guestRepository.findByEmail(command.getEmail());
        if (registrationEmail.isPresent()) {
            throw new EmailAddressAlreadyExistsException(command.getEmail());
        } else {
            Guest guestToSave = modelMapper.map(command, Guest.class);
            guestToSave.setEnabled(false);
            guestToSave.setActivation(UUID.randomUUID().toString());
            guestToSave.setPassword(passwordEncoder.encode(command.getPassword()));
            guestToSave.setRoles(List.of(UserRole.ROLE_GUEST_USER));
            Guest savedGuest = guestRepository.save(guestToSave);
            emailService.notifyUser(command.getEmail(), "Registered guest", "Dear " + guestToSave.getLastName() + "," + "\nCongratulation! Your registration was successful!" + " " + "\nActivation code: " + guestToSave.getActivation() + "\nBest regards, \nHotel Coder Team");
            log.info("Guest save successful.");
            return modelMapper.map(savedGuest, GuestInfo.class);
        }
    }

    public String guestActivation(String code) {
        Optional<Guest> guest = guestRepository.findByActivation(code);
        if (guest.isEmpty()) {
            return "No result";
        }
        Guest guestToActivate = guest.get();
        guestToActivate.setEnabled(true);
        guestToActivate.setActivation("");
        guestRepository.save(guestToActivate);
        log.info("Guest activation is successful.");
        return "Activation successful";
    }

    public GuestInfo updateGuestData(Integer guestId, GuestUpdateCommand command) {
        Guest guestToUpdate = findGuestById(guestId);
        modelMapper.map(command, guestToUpdate);
        log.info("Guest data is update.");
        return modelMapper.map(guestToUpdate, GuestInfo.class);
    }

    public Guest findGuestById(Integer guestId) {
        Optional<Guest> guestOptional = guestRepository.findById(guestId);
        if (guestOptional.isEmpty()) {
            throw new GuestNotFoundByIdException(guestId);
        }
        return guestOptional.get();
    }

    public void deleteGuest(Integer id) {
        Guest toUpdate = findGuestById(id);
        emailService.notifyUser(findGuestById(id).getEmail(), "Sorry, I miss you", "Dear " + toUpdate.getLastName() + "," + "We are sorry, that your deleted account." + "\nBest regards, \nHotel Coder Team");
        log.info("Guest is deleted.");
        guestRepository.delete(toUpdate);
    }

    public GuestInfo loginGuest(GuestLoginCommand command) {
        Guest guestToLogin = findGuestByEmail(command.getEmail());
        if (!passwordEncoder.matches(command.getPassword(), guestToLogin.getPassword())) {
            throw new WrongPasswordException();
        }
        return modelMapper.map(guestToLogin, GuestInfo.class);
    }

    public Guest findGuestByEmail(String email) {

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

//    @Override
//    public UserDetails loadUserByUsername(String email) throws EmailAddressAlreadyExistsException {
//
//        Guest guest = guestRepository.findById(Integer.valueOf(email))
//                .orElseThrow(() -> new EmailAddressAlreadyExistsException("email not found"));
//
//        String[] roles = guest.getRoles().stream()
//                .map(Enum::toString)
//                .toArray(String[]::new);
//
//        return User
//                .withUsername(guest.getEmail())
//                .authorities(AuthorityUtils.createAuthorityList(roles))
//                .password(guest.getPassword())
//                .build();
//
//    }
}
