package hu.progmasters.hotel.exception;

import java.time.LocalDate;

public class EndDayNotValidException extends RuntimeException {

    private final LocalDate endDay;

    public EndDayNotValidException(LocalDate endDay) {
        this.endDay = endDay;
    }

    public LocalDate getEndDay() {
        return endDay;
    }
}
