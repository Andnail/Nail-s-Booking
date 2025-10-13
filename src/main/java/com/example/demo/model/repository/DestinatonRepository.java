package com.example.demo.model.repository;

import com.example.demo.model.entities.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface DestinatonRepository extends JpaRepository<Destination, Long> {
    @Query(value = "SELECT d.city_name FROM destinations d", nativeQuery = true)
    List<String> findAllCityNames();


    @Query(value = "SELECT d.id FROM destinations d WHERE d.city_name = :name", nativeQuery = true)
    Long findCityIdByName(@Param("name") String name);

}
