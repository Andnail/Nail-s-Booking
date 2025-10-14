package com.example.demo.service;

import com.example.demo.model.dto.FlightCreatingDTO;
import com.example.demo.model.dto.FlightDTO;
import com.example.demo.model.entities.Flight;
import com.example.demo.model.repository.AircompanyRepository;
import com.example.demo.model.repository.DestinatonRepository;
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
    private final DestinatonRepository destinatonRepository;
    private final AircompanyRepository aircompanyRepository;

    public FlightsService(FlightRepostory flightRepostory , DestinatonRepository destinatonRepository, AircompanyRepository aircompanyRepository ){
        this.flightRepostory = flightRepostory;
        this.destinatonRepository = destinatonRepository;
        this.aircompanyRepository = aircompanyRepository;
    }

    public Flight createFlight(FlightCreatingDTO flight){
        Long aircompanyId = aircompanyRepository.findAircompanyIdByTitle(flight.getAircompany());
        Long cityFromId = destinatonRepository.findCityIdByName(flight.getDestinationFrom());
        Long cityToId = destinatonRepository.findCityIdByName(flight.getDestinationTo());

        return flightRepostory.save(
                aircompanyId,
                cityFromId,
                cityToId,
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
