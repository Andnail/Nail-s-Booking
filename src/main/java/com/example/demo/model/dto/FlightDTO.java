package com.example.demo.model.dto;

import com.example.demo.model.entities.Aircompany;
import com.example.demo.model.entities.Destination;
import lombok.*;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class FlightDTO {
    private Long id;
    private String aircompany;
    private String destinationFrom;
    private String destinationTo;
    private Date dateDeparture;
    private Date dateArrive;
    private BigDecimal costPerPerson;
    private int freeSeats;


}