package com.example.demo.controller;

import com.example.demo.service.FlightsService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;


class FlightControllerTest {
    @Mock
    private FlightsService flightsService;

    @InjectMocks
    private FlightController flightController;

    @Test
    void createFlightByAdmin() {


    }

    @Test
    void deleteFlight() {
    }
}