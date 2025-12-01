package com.example.clinica.service;

import com.example.clinica.DTO.PacienteInputDTO;
import com.example.clinica.DTO.PacienteViewDTO;
import com.example.clinica.entity.Gsanguineo;
import com.example.clinica.entity.Paciente;
import com.example.clinica.repository.GsanguineoRepository;
import com.example.clinica.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private GsanguineoRepository gsanguineoRepository;

    public List<PacienteViewDTO> getAll() {
        return pacienteRepository.findAll().stream()
                .map(PacienteViewDTO::fromEntity)
                .toList();
    }

    public List<PacienteViewDTO> getActivos() {
        return pacienteRepository.findAllByActivoTrue().stream()
                .map(PacienteViewDTO::fromEntity)
                .toList();
    }

    public Optional<PacienteViewDTO> getById(Long id) {
        return pacienteRepository.findById(id)
                .map(PacienteViewDTO::fromEntity);
    }

    public PacienteViewDTO save(PacienteInputDTO dto) {
        Gsanguineo gs = gsanguineoRepository.findById(dto.getGrupoSanguineoId())
                .orElseThrow(() -> new IllegalArgumentException("Grupo sanguíneo no encontrado"));

        Paciente paciente = dto.toEntity(gs);
        Paciente saved = pacienteRepository.save(paciente);
        return PacienteViewDTO.fromEntity(saved);
    }

    public PacienteViewDTO update(Long id, PacienteInputDTO dto) {
        Gsanguineo gs = gsanguineoRepository.findById(dto.getGrupoSanguineoId())
                .orElseThrow(() -> new IllegalArgumentException("Grupo sanguíneo no encontrado"));

        Paciente paciente = dto.toEntity(gs);
        paciente.setId(id);
        Paciente updated = pacienteRepository.save(paciente);
        return PacienteViewDTO.fromEntity(updated);
    }

    public boolean reactivate(Long id) {
        return pacienteRepository.findById(id).map(paciente -> {
            paciente.setActivo(true);
            pacienteRepository.save(paciente);
            return true;
        }).orElse(false);
    }

    public boolean deactivate(Long id) {
        return pacienteRepository.findById(id).map(paciente -> {
            paciente.setActivo(false);
            pacienteRepository.save(paciente);
            return true;
        }).orElse(false);
    }

    public boolean existsById(Long id) {
        return pacienteRepository.existsById(id);
    }
}