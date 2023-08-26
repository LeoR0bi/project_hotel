package hu.progmasters.hotel.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GuestInfo {

    private String email;
    private String firstName;
    private String surName;
    private Integer phoneNumber;
    private String address;
    private Date birthDate;
}
