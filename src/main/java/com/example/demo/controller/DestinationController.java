package com.example.demo.controller;

import com.example.demo.service.DestinatonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {
    private final DestinatonService destinatonService;

    public DestinationController (DestinatonService destinatonService){
        this.destinatonService = destinatonService;
    }

    @GetMapping
    ResponseEntity <List<String>> getAllDestinations(){
        List<String> cities = destinatonService.getAllCityNames();
        return ResponseEntity.ok(cities);
    }


}
