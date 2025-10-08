package com.example.demo.controller;

import com.example.demo.model.dto.ReviewDTO;
import com.example.demo.model.entities.Review;
import com.example.demo.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    private final ReviewService reviewService;

public ReviewController (ReviewService reviewService){
        this.reviewService = reviewService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Review>> getReviewsByUserId(@PathVariable Long userId) {
        List<Review> reviews = reviewService.findReviewsByUserId(userId);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<Review>> getReviewsByHotelId(@PathVariable Long hotelId) {
        List<Review> reviews = reviewService.findReviewsByHotelId(hotelId);
        return ResponseEntity.ok(reviews);
    }

    @PostMapping
    public ResponseEntity<Review> createReview(@RequestBody ReviewDTO review) {
        Review savedReview = reviewService.createReview(review);
        return ResponseEntity.ok(savedReview);
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Review> updateReview(
//            @PathVariable Long id,
//            @RequestParam Long hotelId,
//            @RequestParam String review,
//            @RequestParam Double score,
//            @RequestParam Long userId) {
//        Review updatedReview = reviewService.updateReview(id, hotelId, review, score, userId);
//        return ResponseEntity.ok(updatedReview);
//    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteReviewByUserId(@PathVariable Long userId) {
        reviewService.deleteReviewByUserId(userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteReviewById(@PathVariable Long id) {
        reviewService.deleteReviewById(id);
        return ResponseEntity.noContent().build();
    }
}
