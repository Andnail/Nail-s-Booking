package com.example.demo.model.dto;

import lombok.Data;

@Data
public class ReviewDTO {
    private Long id;
    private Long userId;
    private String userName;
    private Long hotelId;
    private String hotelTitle;
    private String review;
    private Double score;
}
