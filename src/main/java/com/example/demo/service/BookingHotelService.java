package com.example.demo.service;

import com.example.demo.model.dto.BookingHotelDTO;
import com.example.demo.model.dto.HotelAvailabilityDTO;
import com.example.demo.model.entities.BookingHotel;
import com.example.demo.model.entities.User;
import com.example.demo.model.repository.BookingHotelRepository;
import com.example.demo.model.repository.DestinatonRepository;
import com.example.demo.model.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Service
public class BookingHotelService {

    private final BookingHotelRepository bookingHotelRepository;
    private final UserRepository userRepository;

    public BookingHotelService(BookingHotelRepository bookingHotelRepository, UserRepository userRepository){
        this.bookingHotelRepository = bookingHotelRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<BookingHotelDTO> findBookedByUserId(Long userId) {
        return bookingHotelRepository.findBookedByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<HotelAvailabilityDTO> findAvailableHotel(String cityTo, int numberOfPeople, Date dayIn, Date dayOut) {
        if (dayIn.compareTo(dayOut) > 0){
            throw new IllegalArgumentException("Day in must be less or same as the day out");
        }
        return bookingHotelRepository.findAvailableHotel(cityTo, numberOfPeople, dayIn, dayOut);
    }

    @Transactional
    public BookingHotel bookHotel(BookingHotel booking){
        BookingHotel book = bookingHotelRepository.bookHotel(booking.getUserId(), booking.getHotelId(), booking.getDateIn(),
                booking.getDateOut(), booking.getRoomTypeId());
        return book;
    }

    @Transactional
    public void deleteByUserId(Long userId) {
        bookingHotelRepository.deleteByUserId(userId);
    }

    @Transactional
    public void deleteById(Long id){
        bookingHotelRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Long getUserIdByLogin(String login) {
        return userRepository.findByLogin(login)
                .map(User::getId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }



}