package com.example.demo.model.repository;

import com.example.demo.model.dto.BookingHotelDTO;
import com.example.demo.model.dto.HotelAvailabilityDTO;
import com.example.demo.model.entities.BookingHotel;
import com.example.demo.model.entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public interface BookingHotelRepository extends JpaRepository<BookingHotel, Long> {

    @Query(value = "SELECT h.title, bh.hotel_id, bh.user_id, bh.date_in, bh.date_out, \n" +
            "rt.tv_presence, rt.wifi_presence, rt.breakfast_included \n" +
            "FROM booking_hotels bh \n" +
            "INNER JOIN hotels h ON h.id = bh.hotel_id \n" +
            "INNER JOIN room_type rt ON rt.id = bh.room_type_id \n" +
            "WHERE bh.user_id = :userId", nativeQuery = true)
    List<BookingHotelDTO> findBookedByUserId(@Param("userId") Long userId);

    @Query(value = "SELECT h.id, h.title, d.city_name, re.score, r.number_of_people, r.tv_presence, r.wifi_presence, r.breakfast_included, " +
            "EXTRACT(DAY FROM AGE(:dayOut, :dayIn)) * r.cost_per_day as total_cost " +
            "FROM hotels h " +
            "inner join destinations d on d.id = h.destination_id " +
            "inner join room_type r on r.hotel_id = h.id " +
            "left join reviews re on re.hotel_id = h.id " +
            "WHERE d.city_name = :cityTo " +
            "AND r.id not in (" +
            "   SELECT DISTINCT r1.id from room_type r1 " +
            "   INNER JOIN booking_hotels bh on bh.room_type_id = r1.id " +
            "   where bh.date_in <= :dayOut AND bh.date_out >= :dayIn " +
            "   group by r1.id " +
            "   having r1.number_of_rooms - COUNT(bh.id) <= :numberOfPeople) ", nativeQuery = true)
    List<HotelAvailabilityDTO> findAvailableHotel(
            @Param("cityTo") String cityTo,
            @Param("numberOfPeople") int numberOfPeople,
            @Param("dayIn") Date dayIn,
            @Param("dayOut") Date dayOut);

    @Transactional(readOnly = true)
    @Query(value = "SELECT title FROM hotels WHERE id = :id ",nativeQuery = true)
    String findHotelTitleById(@Param("id") Long id);

    @Transactional(readOnly = true)
    @Query(value = "SELECT id FROM hotels WHERE title = :title ",nativeQuery = true)
    Long findHotelIdByTitle(@Param("title") String title);

    @Query(value = "INSERT INTO booking_hotels (user_id, hotel_id, date_in, date_out, room_type_id) VALUES (:user_id, :hotel_id, :date_in, :date_out, :room_type_id) RETURNING *", nativeQuery = true)
    BookingHotel bookHotel(@Param("user_id") Long userId, @Param("hotel_id") Long hotelId, @Param("date_in") Date dateIn, @Param("date_out") Date dateOut, @Param("room_type_id") Long id);

    @Modifying
    @Query(value = "DELETE FROM booking_hotels WHERE user_id = :userId", nativeQuery = true)
    void deleteByUserId(@Param("userId") Long userId);
}