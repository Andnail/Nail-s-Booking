package com.example.demo.model.repository;

import com.example.demo.model.entities.Aircompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AircompanyRepository extends JpaRepository<Aircompany, Long> {

    @Query(value = "SELECT a.id FROM aircompany a WHERE a.title = :title ", nativeQuery = true)
    Long findAircompanyIdByTitle(@Param("title") String title);



    @Query(value = "SELECT title FROM aircompany",nativeQuery = true)
    List<String> findAllNames();
}
