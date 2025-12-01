package com.example.clinica.service;

import com.example.clinica.DTO.AreaInputDTO;
import com.example.clinica.DTO.AreaViewDTO;
import com.example.clinica.entity.Area;
import com.example.clinica.repository.AreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AreaService {

    @Autowired
    private AreaRepository areaRepository;

    public List<AreaViewDTO> getAll() {
        return areaRepository.findAll()
                .stream()
                .map(AreaViewDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public Optional<Area> getById(Long id) {
        return areaRepository.findById(id);
    }

    public AreaViewDTO saveFromDTO(AreaInputDTO dto) {
        Area area = dto.toEntity();
        return AreaViewDTO.fromEntity(areaRepository.save(area));
    }

    public void delete(Long id) {
        areaRepository.deleteById(id);
    }
}
