package com.example.demo.controller;

import com.example.demo.model.dto.BookingHotelDTO;
import com.example.demo.model.dto.HotelAvailabilityDTO;
import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entities.BookingHotel;
import com.example.demo.service.BookingHotelService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.AccessDeniedException;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/booking-hotels")
public class BookingHotelController {

    private final BookingHotelService bookingHotelService;
    private final UserService userService;

    public BookingHotelController(BookingHotelService bookingHotelService, UserService userService) {
        this.bookingHotelService = bookingHotelService;
        this.userService = userService;
    }


    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingHotelDTO>> findBookedByUserId(@PathVariable Long userId) {
        if (!SecurityContextHolder.getContext().getAuthentication().getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            String currentUserLogin = SecurityContextHolder.getContext().getAuthentication().getName();
            UserDTO user = userService.getUserByLogin(currentUserLogin);
            if (!user.getId().equals(userId)) {
                throw new AccessDeniedException("Access denied: You can only view your own bookings");
            }
        }
        return ResponseEntity.ok(bookingHotelService.findBookedByUserId(userId));
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/available")
    public ResponseEntity<List<HotelAvailabilityDTO>> findAvailableHotel(
            @RequestParam String cityTo,
            @RequestParam int numberOfPeople,
            @RequestParam String dayIn,
            @RequestParam String dayOut) {
        Date checkInDate = Date.valueOf(dayIn);
        Date checkOutDate = Date.valueOf(dayOut);
        return ResponseEntity.ok(bookingHotelService.findAvailableHotel(cityTo, numberOfPeople, checkInDate, checkOutDate));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<BookingHotel> bookHotel(@Valid @RequestBody BookingHotel request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long currentUserId = bookingHotelService.getUserIdByLogin(authentication.getName());
        if (!request.getUserId().equals(currentUserId)) {
            throw new IllegalArgumentException("You can only book hotels for yourself");
        }

        BookingHotel booking = new BookingHotel();
        booking.setUserId(request.getUserId());
        booking.setHotelId(request.getHotelId());
        booking.setDateIn(request.getDateIn());
        booking.setDateOut(request.getDateOut());
        booking.setRoomTypeId(request.getRoomTypeId());

        BookingHotel createdBooking = bookingHotelService.bookHotel(booking);
        return new ResponseEntity<>(createdBooking, HttpStatus.CREATED);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteByUserId(@PathVariable Long userId) {
        bookingHotelService.deleteByUserId(userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        bookingHotelService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}