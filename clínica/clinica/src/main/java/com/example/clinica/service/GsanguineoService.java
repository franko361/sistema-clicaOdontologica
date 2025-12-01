package com.example.clinica.service;

import com.example.clinica.entity.Gsanguineo;
import com.example.clinica.repository.GsanguineoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GsanguineoService {

    @Autowired
    private GsanguineoRepository gsanguineoRepository;

    public List<Gsanguineo> getAll() {
        return gsanguineoRepository.findAll();
    }

    public Optional<Gsanguineo> getById(Long id) {
        return gsanguineoRepository.findById(id);
    }

    public Gsanguineo save(Gsanguineo gsanguineo) {
        return gsanguineoRepository.save(gsanguineo);
    }

    public void delete(Long id) {
        gsanguineoRepository.deleteById(id);
    }
}
