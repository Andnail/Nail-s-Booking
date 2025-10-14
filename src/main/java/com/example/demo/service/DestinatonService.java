package com.example.demo.service;

import com.example.demo.model.repository.DestinatonRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DestinatonService {
    private final DestinatonRepository destinatonRepository;

    public DestinatonService (DestinatonRepository destinatonRepository){
        this.destinatonRepository = destinatonRepository;
    }
    @Transactional(readOnly = true)
    public List<String> getAllCityNames(){
        return destinatonRepository.findAllCityNames();
    }


}
