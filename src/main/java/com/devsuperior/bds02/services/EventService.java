package com.devsuperior.bds02.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsuperior.bds02.dto.EventDTO;
import com.devsuperior.bds02.entities.Event;
import com.devsuperior.bds02.exceptions.NotFoundException;
import com.devsuperior.bds02.repositories.EventRepository;

import jakarta.transaction.Transactional;

@Service
public class EventService {

    @Autowired
    private EventRepository repository;

    @Autowired
    private CityService cityService;

   
    @Transactional
    public EventDTO update(EventDTO dto, Long id) {
        
        Event entity = repository.findById(id).orElseThrow(() -> new NotFoundException("not found"));

        entity.setName(dto.getName());
        entity.setDate(dto.getDate());
        entity.setUrl(dto.getUrl());
        entity.setCity(cityService.findById(dto.getCityId()));        

        entity = repository.save(entity);

        EventDTO response = new EventDTO(entity);

        return response;
    }
}
