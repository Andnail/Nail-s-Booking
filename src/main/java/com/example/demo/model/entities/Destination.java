package com.example.demo.model.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table( name = "destinations")
public class Destination {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "city_name", nullable = false)
    private String cityName;
    @Column(name = "country_name", nullable = false)
    private String countryName;
}
