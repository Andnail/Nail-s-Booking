package com.example.demo.controller;

import com.example.demo.model.dto.FlightCreatingDTO;
import com.example.demo.model.dto.FlightDTO;
import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entities.Flight;
import com.example.demo.service.FlightsService;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.sql.Date;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightsService flightsService;

    public FlightController(FlightsService flightsService){
        this.flightsService = flightsService;
    }

    @PostMapping("/admin/register")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Flight> createFlightByAdmin(@RequestBody FlightCreatingDTO flight) {
        if (flight.getDateDeparture().after(flight.getDateArrive())){
            throw new IllegalArgumentException("Departure date must be before arrive date");
        }
        Flight createdFlight = flightsService.createFlight(flight);
        return new ResponseEntity<>(createdFlight, HttpStatus.CREATED);
    }

    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFlight(@PathVariable Long id){
        flightsService.deleteFlightById(id);
        return ResponseEntity.noContent().build();
    }
}
