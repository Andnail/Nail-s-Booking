package com.example.demo.model.repository;

import com.example.demo.model.dto.FlightDTO;
import com.example.demo.model.entities.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.Optional;

public interface FlightRepostory extends JpaRepository<Flight, Long> {
    @Query(value = "INSERT INTO flights (aircompany_id, destination_from, destination_to, date_departure, date_arrive, cost_per_person, free_seats) VALUES" +
            "(:aircompany_id, :destination_from, :destination_to, :date_departure, :date_arrive, :cost_per_person, :free_seats) RETURNING *", nativeQuery = true)
    Flight save(
            @Param("aircompany_id") Long aircompanyId,
            @Param("destination_from") Long destinationFrom,
            @Param("destination_to") Long destinationTo,
            @Param("date_departure") Date dateDeparture,
            @Param("date_arrive") Date dateArrive,
            @Param("cost_per_person")BigDecimal costPerPerson,
            @Param("free_seats") int freeSeats);

    @Query(value = "DELETE FROM flights WHERE id = :id RETURNING *", nativeQuery = true)
    void deleteFlightById(@Param("id") Long id);

}

