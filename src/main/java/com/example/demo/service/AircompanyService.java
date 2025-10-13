package com.example.demo.service;

import com.example.demo.model.entities.Aircompany;
import com.example.demo.model.repository.AircompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AircompanyService {
    private final AircompanyRepository aircompanyRepository;

    public AircompanyService (AircompanyRepository aircompanyRepository){
        this.aircompanyRepository = aircompanyRepository;
    }

    @Transactional(readOnly = true)
    public List<String> getAllTitles(){
        return aircompanyRepository.findAllNames();
    }

}
