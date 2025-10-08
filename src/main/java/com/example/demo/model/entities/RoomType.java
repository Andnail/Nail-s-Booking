package com.example.demo.model.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "room_type")
@Data
public class RoomType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hotel_id", nullable = false)
    Long hotelId;

    @Column(name = "tv_presence", nullable = false)
    Boolean tvPresence;

    @Column(name = "wifi_presence", nullable = false)
    Boolean wifiPresence;

    @Column(name = "breakfast_included", nullable = false)
    Boolean breakfastIncluded;

    @Column(name = "number_of_people", nullable = false)
    int numberOfPeople;

    @Column(name = "cost_per_day", nullable = false)
    BigDecimal costPerDay;
}
