package com.example.demo.model.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@Table( name = "reviews")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private int userId;

    @Column(name = "hotel_id", nullable = false)
    private int hotelId;

    @Column(name = "review")
    private String review;

    @Column(name = "score", nullable = false)
    private double score;
}
