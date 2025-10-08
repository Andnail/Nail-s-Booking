package com.example.demo.model.repository;

import com.example.demo.model.dto.ReviewDTO;
import com.example.demo.model.entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReviewRepository extends JpaRepository <Review, Long> {

    @Query(value = "SELECT  r.* FROM reviews r WHERE r.user_id = :user_id", nativeQuery = true)
    List<Review> findAllReviewsByUserId(@Param("user_id") Long userId);

    @Query(value = "SELECT r.* FROM reviews r WHERE r.hotel_id = :hotel_id", nativeQuery = true)
    List<Review> findAllReviewsByHotelId(@Param("hotel_id") Long hotelId);

    @Query(value = "INSERT INTO  reviews (hotel_id, review, score, user_id) VALUES (:hotel_id, :review, :score, :user_id) RETURNING *", nativeQuery = true)
    Review save(@Param("hotel_id") Long hotelId, @Param("review") String review, @Param("score") Double score, @Param("user_id") Long userId);

    @Query(value = "UPDATE reviews SET hotel_id = :hotel_id, review = :review, score = :score, user_id = :user_id RETURNING *", nativeQuery = true)
    Review update(@Param("id")Long id, @Param("hotel_id") Long hotelId, @Param("review") String review, @Param("score") Double score, @Param("user_id") Long userId);

    @Query(value = "DELETE FROM reviews r WHERE r.user_id = :user_id", nativeQuery = true)
    void deleteReviewByUserId(@Param("user_id") Long userId);

    @Modifying
    @Query(value = "DELETE FROM reviews r WHERE r.id = :id ", nativeQuery = true)
    void deleteReviewById(@Param("id") Long id);

}
