package hu.progmasters.hotel.exception;/*
 * Copyright © Progmasters (QTC Kft.), 2018.
 * All rights reserved. No part or the whole of this Teaching Material (TM) may be reproduced, copied, distributed,
 * publicly performed, disseminated to the public, adapted or transmitted in any form or by any means, including
 * photocopying, recording, or other electronic or mechanical methods, without the prior written permission of QTC Kft.
 * This TM may only be used for the purposes of teaching exclusively by QTC Kft. and studying exclusively by QTC Kft.’s
 * students and for no other purposes by any parties other than QTC Kft.
 * This TM shall be kept confidential and shall not be made public or made available or disclosed to any unauthorized person.
 * Any dispute or claim arising out of the breach of these provisions shall be governed by and construed in accordance with the laws of Hungary.
 */

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ValidationError>> handleValidationError(MethodArgumentNotValidException exception) {
        List<ValidationError> validationErrors = exception.getFieldErrors()
                .stream()
                .map(fieldError -> new ValidationError(fieldError.getField(), fieldError.getDefaultMessage()))
                .collect(Collectors.toList());
        return new ResponseEntity<>(validationErrors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EndDayNotValidException.class)
    public ResponseEntity<List<ValidationError>> handleEndDayNotValid(EndDayNotValidException exception) {
        return new ResponseEntity<>(
                List.of(new ValidationError("endDay", "End day: " + exception.getEndDay()
                        + " must be after start day!")), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ReservationNotFoundException.class)
    public ResponseEntity<List<ValidationError>> handleReservationNotFound(ReservationNotFoundException exception) {
        ValidationError validationError = new ValidationError("reservationId",
                "Reservation not found by id: " + exception.getId());
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RoomNotFoundException.class)
    public ResponseEntity<List<ValidationError>> handleRoomNotFound(RoomNotFoundException exception) {
        ValidationError validationError = new ValidationError("roomId",
                "Room not found with id: " + exception.getRoomId());
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ReservationAlreadyPresentException.class)
    public ResponseEntity<List<ValidationError>> handleReservationAlreadyPresent() {
        return new ResponseEntity<>(
                List.of(new ValidationError("reservation", "Reservation already present.")),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(GuestNotFoundByEmailException.class)
    public ResponseEntity<List<ValidationError>> handleGuestNotFoundByEmail(GuestNotFoundByEmailException exception) {
        return new ResponseEntity<>(
                List.of(new ValidationError("email", "no guest found with this email address: "
                        + exception.getEmail())),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(GuestNotFoundByIdException.class)
    public ResponseEntity<List<ValidationError>> handleGuestNotFoundById(GuestNotFoundByIdException exception) {
        return new ResponseEntity<>(
                List.of(new ValidationError("guestId", "no guest found with id: "
                        + exception.getGuestId())),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EmployeeNotFoundByIdException.class)
    public ResponseEntity<List<ValidationError>> handleEmployeeIdNotFoundById(EmployeeNotFoundByIdException exception) {
        return new ResponseEntity<>(
                List.of(new ValidationError("employeeId", "no employee found with this id "
                        + exception.getEmployeeId())),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EmailAddressAlreadyExistsException.class)
    public ResponseEntity<List<ValidationError>> handleEmailAddressAlreadyExists(EmailAddressAlreadyExistsException exception) {
        return new ResponseEntity<>(
                List.of(new ValidationError("email", "this email address already exists"
                        + exception.getEmail())),
                HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(WrongPasswordException.class)
    public ResponseEntity<List<ValidationError>> handleWrongPassword(WrongPasswordException exception) {
        logger.error("Wrong password ", exception);
        ValidationError validationError = new ValidationError("password", "Wrong password, please try again!");
        return new ResponseEntity<>(List.of(validationError), HttpStatus.BAD_REQUEST);
    }

}
