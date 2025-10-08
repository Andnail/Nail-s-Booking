package com.example.demo.service;

import com.example.demo.model.dto.ReviewDTO;
import com.example.demo.model.entities.Review;
import com.example.demo.model.repository.BookingHotelRepository;
import com.example.demo.model.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final BookingHotelRepository bookingHotelRepository;

    public ReviewService(ReviewRepository reviewRepository, BookingHotelRepository bookingHotelRepository){
        this.reviewRepository = reviewRepository;
        this.bookingHotelRepository = bookingHotelRepository;
    }

    @Transactional
    //public Review createReview (String hotelTitle, String review, Double score, Long userId){
    public Review createReview (ReviewDTO review){
        if (review.getHotelTitle() == null){
            throw new IllegalArgumentException("Invalid hotelId");
        }
        if (review.getUserId() == null || review.getUserId() <= 0){
            throw new IllegalArgumentException("Invalid userId");
        }
        if (review.getScore() == null || review.getScore() <= 0){
            throw new IllegalArgumentException("Invalid score");
        }

        return reviewRepository.save(
                review.getHotelId(),
                review.getReview(),
                review.getScore(),
                review.getUserId()
        );
    }

    @Transactional
    public void deleteReviewByUserId (Long userId){
        if (userId == null || userId <= 0){
            throw new IllegalArgumentException("Invalid userId");
        }
        reviewRepository.deleteReviewByUserId(userId);
    }

    @Transactional
    public void deleteReviewById (Long id){
        if (id == null || id <= 0){
            throw new IllegalArgumentException("Invalid id");
        }
        reviewRepository.deleteReviewById(id);
    }

    @Transactional
    public Review updateReview (Long id, Long hotelId, String review, Double score, Long userId){
        if (id == null || id <= 0){
            throw new IllegalArgumentException("Invalid id");
        }
        if (hotelId == null || hotelId <= 0){
            throw new IllegalArgumentException("Invalid hotelId");
        }
        if (userId == null || userId <= 0){
            throw new IllegalArgumentException("Invalid userId");
        }
        if (score == null || score <= 0){
            throw new IllegalArgumentException("Invalid score");
        }
        Review updatedReview = reviewRepository.update(id, hotelId, review, score, userId);
        if (updatedReview == null){
            throw new NoSuchElementException("Review not found");
        }
        return updatedReview;
    }

    @Transactional(readOnly = true)
    public List<Review> findReviewsByHotelId(Long hotelId) {
        if (hotelId == null || hotelId <= 0) {
            throw new IllegalArgumentException("Invalid hotelId");
        }
        return reviewRepository.findAllReviewsByHotelId(hotelId);
    }

    @Transactional(readOnly = true)
    public List<Review> findReviewsByUserId(Long userId) {
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("Invalid userId");
        }
        return reviewRepository.findAllReviewsByUserId(userId);
    }
}
