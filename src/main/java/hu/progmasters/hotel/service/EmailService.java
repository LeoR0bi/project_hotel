package hu.progmasters.hotel.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void notifyUser(String email, String subject, String content) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("hotelcoder@hotelcoder.com");
        message.setSubject(subject);
        message.setText(content);
        message.setTo(email);
        mailSender.send(message);
    }
}
