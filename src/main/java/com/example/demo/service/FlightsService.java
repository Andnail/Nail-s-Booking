package com.example.demo.service;

import com.example.demo.model.entities.Flight;
import com.example.demo.model.repository.FlightRepostory;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.NoSuchElementException;

@Service
@Transactional
public class FlightsService {

    private final FlightRepostory flightRepostory;

    public FlightsService(FlightRepostory flightRepostory){
        this.flightRepostory = flightRepostory;
    }

    public Flight createFlight(Flight flight){
        return flightRepostory.save(
                flight.getAircompany().getId(),
                flight.getDestinationFrom().getId(),
                flight.getDestinationTo().getId(),
                flight.getDateDeparture(),
                flight.getDateArrive(),
                flight.getCostPerPerson(),
                flight.getFreeSeats());

    }
//Long aircompanyId,
//            @Param("destination_from") Long destinationFrom,
//            @Param("destination_to") Long destinationTo,
//            @Param("date_departure") Date dateDeparture,
//            @Param("date_arrive") Date dateArrive,
//            @Param("cost_per_person")BigDecimal costPerPerson,
//            @Param("free_seats") int freeSeats);
    public void deleteFlightById(Long id){
        if (!flightRepostory.existsById(id)){
            throw new NoSuchElementException("There's no such flight");
        }
        flightRepostory.deleteFlightById(id);
    }
}
