package com.example.demo.model.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

@Data
@Entity
@NoArgsConstructor
@Table(name = "flights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "aircompany_id", nullable = false) // columnDefinition = "bigint"
    private Aircompany aircompany;

    @ManyToOne
    @JoinColumn(name = "destination_from", nullable = false)
    private Destination destinationFrom;

    @ManyToOne
    @JoinColumn(name = "destination_to", nullable = false)
    private Destination destinationTo;

    @Column(name = "date_departure", nullable = false)
    private Date dateDeparture;

    @Column(name = "date_arrive", nullable = false)
    private Date dateArrive;

    @Column(name = "cost_per_person", nullable = false, columnDefinition = "numeric")
    private BigDecimal costPerPerson;

    @Column(name = "free_seats", nullable = false)
    private Integer freeSeats;
}