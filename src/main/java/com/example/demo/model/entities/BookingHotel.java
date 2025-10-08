package com.example.demo.model.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table( name = "booking_hotels")
public class BookingHotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "date_in", nullable = false)
    private Date dateIn;

    @Column(name = "date_out", nullable = false)
    private Date dateOut;

    @Column(name = "room_type_id")
    private Long roomTypeId;
}
