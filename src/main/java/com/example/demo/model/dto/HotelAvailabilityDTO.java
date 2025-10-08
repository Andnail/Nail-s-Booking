package com.example.demo.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class HotelAvailabilityDTO {
    private Long id;
    private String title;
    private String cityName;
    private Double score;
    private int numberOfPeople;
    private Boolean tvPresence;
    private Boolean wifiPresence;
    private Boolean breakfastIncluded;
    private BigDecimal totalCost;
}