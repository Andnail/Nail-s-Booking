package com.example.demo.model.repository;

import com.example.demo.model.dto.FlightDTO;
import com.example.demo.model.entities.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Transactional
public interface BookingFlightRepository extends JpaRepository<Flight, Long> {

    @Query(value = "SELECT f.id, ac.title AS aircompany_name, dt.city_name AS destination_to, df.city_name AS destination_from, " +
            "f.date_departure, f.date_arrive, f.cost_per_person, f.free_seats " +
            "FROM flights f " +
            "INNER JOIN destinations dt ON dt.id = f.destination_to " +
            "INNER JOIN destinations df ON df.id = f.destination_from " +
            "INNER JOIN aircompany ac ON ac.id = f.aircompany_id " +
            "WHERE dt.city_name = :destination_to " +
            "AND df.city_name = :destination_from " +
            "AND f.date_departure = :date_departure " +
            "AND f.free_seats >= :free_seats", nativeQuery = true)
    List<FlightDTO> findAllFlightsByDestinationsAndDate(
            @Param("destination_to") String to,
            @Param("destination_from") String from,
            @Param("date_departure") Date date,
            @Param("free_seats") int numberOfPeople);

    @Query(value = "SELECT f.id,  ac.title AS aircompany_name, df.city_name AS destination_from, dt.city_name AS destination_to, " +
            "            f.date_departure, f.date_arrive, f.cost_per_person, f.free_seats " +
            "            FROM flights f " +
            "            INNER JOIN destinations dt ON dt.id = f.destination_to " +
            "            INNER JOIN destinations df ON df.id = f.destination_from " +
            "            INNER JOIN aircompany ac ON ac.id = f.aircompany_id " +
            "            WHERE dt.city_name = :destination_to" +
            "            AND df.city_name = :destination_from" +
            "            AND f.free_seats >= :free_seats", nativeQuery = true)
    List<FlightDTO> fingAllFlightsByDestinations(
            @Param("destination_to") String to,
            @Param("destination_from") String from,
            @Param("free_seats") int numberOfPeople);

    //

    @Query(value = "WITH first_leg AS (" +
            "            SELECT f.id, ac.title AS aircompany_name, dt.city_name AS destination_to, \n" +
            "                   df.city_name AS destination_from, f.date_departure, f.date_arrive, \n" +
            "                   f.cost_per_person, f.free_seats, f.destination_to AS transfer_point \n" +
            "            FROM flights f\n" +
            "            INNER JOIN destinations df ON df.id = f.destination_from \n" +
            "            INNER JOIN destinations dt ON dt.id = f.destination_to \n" +
            "            INNER JOIN aircompany ac ON ac.id = f.aircompany_id \n" +
            "            WHERE df.city_name = :destination_from\n" +
            "            AND f.free_seats >= 1\n" +
            "        ), \n" +
            "        second_leg AS (\n" +
            "            SELECT f.id, ac.title AS aircompany_name, dt.city_name AS destination_to, \n" +
            "                   df.city_name AS destination_from, f.date_departure, f.date_arrive, \n" +
            "                   f.cost_per_person, f.free_seats, f.destination_from AS transfer_point \n" +
            "            FROM flights f\n" +
            "            INNER JOIN destinations df ON df.id = f.destination_from \n" +
            "            INNER JOIN destinations dt ON dt.id = f.destination_to \n" +
            "            INNER JOIN aircompany ac ON ac.id = f.aircompany_id \n" +
            "            WHERE dt.city_name = :destination_to \n" +
            "            AND f.free_seats >= 1\n" +
            "        ) \n" +
            "        \n" +
            "\t\t\n" +
            "\t\tSELECT f1.id, f1.aircompany_name, f1.destination_from, f1.destination_to, \n" +
            "               f1.date_departure, f1.date_arrive, f1.cost_per_person, f1.free_seats \n" +
            "        FROM first_leg f1 \n" +
            "        INNER JOIN second_leg f2 ON f1.transfer_point = f2.transfer_point \n" +
            "        WHERE EXTRACT( DAY FROM AGE(f2.date_departure , f1.date_arrive)) >= 1 \n" +
            "        \n" +
            "\t\t\n" +
            "\t\tUNION ALL \n" +
            "        SELECT f2.id, f2.aircompany_name,  f2.destination_from, f2.destination_to, \n" +
            "               f2.date_departure, f2.date_arrive, f2.cost_per_person, f2.free_seats \n" +
            "        FROM first_leg f1 \n" +
            "        INNER JOIN second_leg f2 ON f1.transfer_point = f2.transfer_point \n" +
            "        WHERE EXTRACT (DAY FROM AGE (f2.date_departure, f1.date_arrive)) >= 1 \n" +
            "        ORDER BY date_departure", nativeQuery = true)
    List<FlightDTO> findAllFlightsWithTransfer(
            @Param("destination_to") String to,
            @Param("destination_from") String from,
            @Param("free_seats") int numberOfPeople);

    @Query(value = "WITH first_leg AS (\n" +
            "            SELECT f.id, ac.title AS aircompany_name, dt.city_name AS destination_to, \n" +
            "                   df.city_name AS destination_from, f.date_departure, f.date_arrive, \n" +
            "                   f.cost_per_person, f.free_seats, f.destination_to AS transfer_point \n" +
            "            FROM flights f\n" +
            "            INNER JOIN destinations df ON df.id = f.destination_from \n" +
            "            INNER JOIN destinations dt ON dt.id = f.destination_to \n" +
            "            INNER JOIN aircompany ac ON ac.id = f.aircompany_id \n" +
            "            WHERE df.city_name = :destination_from\n" +
            "            AND f.date_departure = :date_departure" +
            "            AND f.free_seats >= 1\n" +
            "        ), \n" +
            "        second_leg AS (\n" +
            "            SELECT f.id, ac.title AS aircompany_name, dt.city_name AS destination_to, \n" +
            "                   df.city_name AS destination_from, f.date_departure, f.date_arrive, \n" +
            "                   f.cost_per_person, f.free_seats, f.destination_from AS transfer_point \n" +
            "            FROM flights f\n" +
            "            INNER JOIN destinations df ON df.id = f.destination_from \n" +
            "            INNER JOIN destinations dt ON dt.id = f.destination_to \n" +
            "            INNER JOIN aircompany ac ON ac.id = f.aircompany_id \n" +
            "            WHERE dt.city_name = :destination_to \n" +
            "            AND f.free_seats >= 1\n" +
            "        ) \n" +
            "        \n" +
            "\t\t\n" +
            "\t\tSELECT f1.id, f1.aircompany_name,  f1.destination_to, f1.destination_from, \n" +
            "               f1.date_departure, f1.date_arrive, f1.cost_per_person, f1.free_seats \n" +
            "        FROM first_leg f1 \n" +
            "        INNER JOIN second_leg f2 ON f1.transfer_point = f2.transfer_point \n" +
            "        WHERE EXTRACT( DAY FROM AGE(f2.date_departure , f1.date_arrive)) >= 1 \n" +
            "        \n" +
            "\t\t\n" +
            "\t\tUNION ALL \n" +
            "        SELECT f2.id, f2.aircompany_name,   f2.destination_to, f2.destination_from,\n" +
            "               f2.date_departure, f2.date_arrive, f2.cost_per_person, f2.free_seats \n" +
            "        FROM first_leg f1 \n" +
            "        INNER JOIN second_leg f2 ON f1.transfer_point = f2.transfer_point \n" +
            "        WHERE EXTRACT (DAY FROM AGE (f2.date_departure, f1.date_arrive)) >= 1 \n" +
            "        ORDER BY date_departure", nativeQuery = true)
    List<FlightDTO> findAllFlightsWithTransferByDate(
            @Param("destination_from") String from,
            @Param("destination_to") String to,
            @Param("date_departure") Date date,
            @Param("free_seats") int numberOfPeople);



    @Query(value = "SELECT f.id, ac.title AS aircompany_name, dt.city_name AS destination_to, df.city_name AS destination_from, " +
            "f.date_departure, f.date_arrive, f.cost_per_person, f.free_seats " +
            "FROM flights f " +
            "INNER JOIN booking_flights bf ON bf.flight_id = f.id " +
            "INNER JOIN users u ON u.id = bf.user_id " +
            "INNER JOIN destinations dt ON dt.id = f.destination_to " +
            "INNER JOIN destinations df ON df.id = f.destination_from " +
            "INNER JOIN aircompany ac ON ac.id = f.aircompany_id " +
            "WHERE u.id = :user_id", nativeQuery = true)
    List<FlightDTO> findAllFlightsByUserId(@Param("user_id") Long id);

    @Modifying
    @Query(value = "INSERT INTO booking_flights (user_id, flight_id) VALUES (:user_id, :flight_id)", nativeQuery = true)
    void bookFlight(@Param("user_id") Long userId, @Param("flight_id") Long flightId);

    @Modifying
    @Query(value = "DELETE FROM booking_flights WHERE user_id = :user_id AND flight_id = :flight_id" , nativeQuery = true)
    void cancelBooking(@Param("user_id") Long userId, @Param("flight_id") Long flightId);

    @Modifying
    @Query(value = "DELETE FROM booking_flights WHERE user_id = :user_id", nativeQuery = true)
    void cancelAllBookingsByUserId(@Param("user_id") Long userId);
}