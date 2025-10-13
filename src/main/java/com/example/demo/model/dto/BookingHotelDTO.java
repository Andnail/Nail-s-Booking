package com.example.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.sql.Date;


@Data
@AllArgsConstructor
public class BookingHotelDTO {
    private String title;
    private Long hotelId;
    private Long userId;
    private Date dateIn;
    private Date dateOut;
    private boolean tvPresence;
    private boolean wifiPresence;
    private boolean breakfastIncluded;
}
