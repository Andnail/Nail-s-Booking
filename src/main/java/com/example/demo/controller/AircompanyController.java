package com.example.demo.controller;

import com.example.demo.service.AircompanyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/aircompany")
public class AircompanyController {
    private final AircompanyService aircompanyService;

    public AircompanyController(AircompanyService aircompanyService){
        this.aircompanyService = aircompanyService;
    }

    @GetMapping
    ResponseEntity<List<String>> getAllAircompanyTitles(){
        List<String> cities = aircompanyService.getAllTitles();
        return ResponseEntity.ok(cities);
    }
}
