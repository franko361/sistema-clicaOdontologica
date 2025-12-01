package com.example.clinica.service;

import com.example.clinica.DTO.RolInputDTO;
import com.example.clinica.DTO.RolViewDTO;
import com.example.clinica.entity.Rol;
import com.example.clinica.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    public List<RolViewDTO> getAll() {
        return rolRepository.findAll()
                .stream()
                .map(RolViewDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public Optional<RolViewDTO> getById(Long id) {
        return rolRepository.findById(id)
                .map(RolViewDTO::fromEntity);
    }

    public RolViewDTO save(RolInputDTO dto) {
        Rol rol = dto.toEntity();
        return RolViewDTO.fromEntity(rolRepository.save(rol));
    }

    public void delete(Long id) {
        rolRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return rolRepository.existsById(id);
    }
}
