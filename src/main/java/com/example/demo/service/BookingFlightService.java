package com.example.demo.service;

import com.example.demo.model.dto.FlightDTO;
import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entities.Flight;
import com.example.demo.model.repository.BookingFlightRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingFlightService {

    private final BookingFlightRepository bookingFlightRepository;
    private final UserService userService;

    public BookingFlightService(BookingFlightRepository bookingFlightRepository, UserService userService){
        this.bookingFlightRepository = bookingFlightRepository;
        this.userService = userService;
    }

    @Transactional(readOnly = true)
    public List<FlightDTO> findAvailableFlights(String destinationFrom, String destinationTo, Date dateDeparture, int numberOfPeople) {

        if (dateDeparture == null) {

            List<FlightDTO> flights = bookingFlightRepository.fingAllFlightsByDestinations(destinationFrom, destinationTo, numberOfPeople);
            if (!flights.isEmpty()){
                return flights;
            }
            else{
                return bookingFlightRepository.findAllFlightsWithTransfer(destinationFrom, destinationTo, numberOfPeople);
            }
        }

        else {

            List<FlightDTO> flights = bookingFlightRepository.findAllFlightsByDestinationsAndDate(destinationFrom, destinationTo, dateDeparture, numberOfPeople);
            if (!flights.isEmpty()) {
                return flights;
            }
            else {
                return bookingFlightRepository.findAllFlightsWithTransferByDate(destinationFrom, destinationTo, dateDeparture, numberOfPeople);
            }
        }
    }

    @Transactional(readOnly = true)
    public List<FlightDTO> findFlightsByUserId(Long userId) {
        userService.getUserById(userId); // Проверка существования пользователя
        List<FlightDTO> flights = bookingFlightRepository.findAllFlightsByUserId(userId);
        return new ArrayList<>(flights);
    }

    @Transactional
    public void bookFlight(Long userId, Long flightId) {
        userService.getUserById(userId);
        Flight flight = bookingFlightRepository.findById(flightId)
                .orElseThrow(() -> new EntityNotFoundException("Flight with id " + flightId + " not found"));
        if (flight.getFreeSeats() <= 0) {
            throw new IllegalStateException("No free seats available for flight id " + flightId);
        }
        bookingFlightRepository.bookFlight(userId, flightId);
        flight.setFreeSeats(flight.getFreeSeats() - 1);
        bookingFlightRepository.save(flight);
    }

    @Transactional
    public void cancelBooking(Long userId, Long flightId) {
        userService.getUserById(userId); // Проверка существования пользователя
        Flight flight = bookingFlightRepository.findById(flightId)
                .orElseThrow(() -> new EntityNotFoundException("Flight with id " + flightId + " not found"));
        bookingFlightRepository.cancelBooking(userId, flightId);
        flight.setFreeSeats(flight.getFreeSeats() + 1);
        bookingFlightRepository.save(flight);
    }

    @Transactional(readOnly = true)
    public Long getUserIdByLogin(String login) {
        UserDTO userDTO = userService.getUserByLogin(login);
        if (userDTO == null || userDTO.getId() == null) {
            throw new EntityNotFoundException("User with login " + login + " not found");
        }
        return userDTO.getId();
    }

    @Transactional
    public void cancelAllBookingsByUserId(Long userId) {
        userService.getUserById(userId); // Проверка существования пользователя
        bookingFlightRepository.cancelAllBookingsByUserId(userId);
    }

    private FlightDTO mapToDTO(Flight flight) {
        FlightDTO dto = new FlightDTO(
                flight.getId(),
                flight.getAircompany().getTitle(),
                flight.getDestinationFrom().getCityName(),
                flight.getDestinationTo().getCityName(),
                flight.getDateDeparture(),
                flight.getDateArrive(),
                flight.getCostPerPerson(),
                flight.getFreeSeats()
        );
        return dto;
    }
}