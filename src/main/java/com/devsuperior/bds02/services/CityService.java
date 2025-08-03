package com.devsuperior.bds02.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.bds02.dto.CityDTO;
import com.devsuperior.bds02.entities.City;
import com.devsuperior.bds02.exceptions.DatabaseException;
import com.devsuperior.bds02.exceptions.NotFoundException;
import com.devsuperior.bds02.repositories.CityRepository;

@Service
public class CityService {

    @Autowired
    private CityRepository repository;

    @Transactional(readOnly = true)
    public List<CityDTO> findAll(Sort sort) {

        List<City> entities = repository.findAll(sort);
        List<CityDTO> dtos = entities.stream()
                .map(x -> new CityDTO(x))
                .collect(Collectors.toList());

        return dtos;
    }

    @Transactional(readOnly = true)
    public City findById(Long id) {

        City entitiy = repository.findById(id).get();       
        

        return entitiy;
    }

    @Transactional
    public CityDTO insert(CityDTO dto) {

        City entity = new City(null, dto.getName());

        entity = repository.save(entity);

        CityDTO response = new CityDTO(entity);

        return response;
    }   

    @Transactional
    public void delete(Long id) {

        if (!repository.existsById(id)) {
            throw new NotFoundException("not found");
        }

        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException("referencial integrity failure");
        }

    }
}
