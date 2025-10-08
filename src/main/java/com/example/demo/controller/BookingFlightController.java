package com.example.demo.controller;

import com.example.demo.model.dto.BookFlightDTO;
import com.example.demo.model.dto.FlightDTO;
import com.example.demo.model.entities.Flight;
import com.example.demo.service.BookingFlightService;
import jakarta.validation.Valid;

import java.sql.Date;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/booking-flights")
@RequiredArgsConstructor
public class BookingFlightController {

    private final BookingFlightService bookingFlightService;

    @GetMapping("/available")
    public ResponseEntity<List<FlightDTO>> findAvailableFlights(
            @RequestParam String destinationTo,
            @RequestParam String destinationFrom,
            @RequestParam (required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date dateDeparture, //@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            @RequestParam int numberOfPeople) {
        List<FlightDTO> flights = bookingFlightService.findAvailableFlights(destinationTo, destinationFrom, dateDeparture, numberOfPeople);
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or @bookingFlightService.getUserIdByLogin(authentication.name) == #userId")
    public ResponseEntity<List<FlightDTO>> getFlightsByUserId(@PathVariable Long userId) {
        List<FlightDTO> flights = bookingFlightService.findFlightsByUserId(userId);
        return ResponseEntity.ok(flights);
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> bookFlight(@Valid @RequestBody BookFlightDTO request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long currentUserId = bookingFlightService.getUserIdByLogin(authentication.getName());
        if (!request.getUserId().equals(currentUserId)) {
            throw new IllegalArgumentException("You can only book flights for yourself");
        }
        bookingFlightService.bookFlight(request.getUserId(), request.getFlightId());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @DeleteMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> cancelBooking(@Valid @RequestBody BookFlightDTO request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long currentUserId = bookingFlightService.getUserIdByLogin(authentication.getName());
        if (!request.getUserId().equals(currentUserId)) {
            throw new IllegalArgumentException("You can only cancel your own bookings");
        }
        bookingFlightService.cancelBooking(request.getUserId(), request.getFlightId());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> cancelAllBookingsByUserId(@PathVariable Long userId) {
        bookingFlightService.cancelAllBookingsByUserId(userId);
        return ResponseEntity.noContent().build();
    }
}