package com.example.demo.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookFlightDTO {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Flight ID is required")
    private Long flightId;
}