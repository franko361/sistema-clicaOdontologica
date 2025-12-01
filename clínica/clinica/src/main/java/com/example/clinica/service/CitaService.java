package com.example.clinica.service;

import com.example.clinica.DTO.CitaInputDTO;
import com.example.clinica.DTO.CitaViewDTO;
import com.example.clinica.entity.*;
import com.example.clinica.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CitaService {

    private final CitaRepository citaRepository;
    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final TratamientoRepository tratamientoRepository;
    private final AreaRepository areaRepository;

    @Autowired
    public CitaService(
            CitaRepository citaRepository,
            UsuarioRepository usuarioRepository,
            PacienteRepository pacienteRepository,
            TratamientoRepository tratamientoRepository,
            AreaRepository areaRepository
    ) {
        this.citaRepository = citaRepository;
        this.usuarioRepository = usuarioRepository;
        this.pacienteRepository = pacienteRepository;
        this.tratamientoRepository = tratamientoRepository;
        this.areaRepository = areaRepository;
    }

    public List<Cita> getAll() {
        return citaRepository.findAll();
    }

    public Optional<Cita> getById(Long id) {
        return citaRepository.findByIdConRelaciones(id);
    }

    public void delete(Long id) {
        citaRepository.deleteById(id);
    }

    public List<Cita> getByUsuarioId(Long usuarioId) {
        return citaRepository.findByUsuarioId(usuarioId);
    }

    public List<Cita> getByPacienteId(Long pacienteId) {
        return citaRepository.findByPacienteId(pacienteId);
    }



    public List<CitaViewDTO> getAllDTOs() {
        return citaRepository.findAll()
                .stream()
                .map(CitaViewDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CitaViewDTO saveFromDTO(CitaInputDTO dto) {
        Paciente paciente = pacienteRepository.findById(dto.getPacienteId()).orElseThrow();
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId()).orElseThrow();
        Tratamiento tratamiento = tratamientoRepository.findById(dto.getTratamientoId()).orElseThrow();
        Area area = areaRepository.findById(dto.getAreaId()).orElseThrow();

        Cita cita;

        if (dto.getId() != null) {
            // Buscar cita existente
            cita = citaRepository.findById(dto.getId()).orElseThrow();
        } else {
            // Crear nueva cita
            cita = new Cita();
        }

        // Asignar nuevos datos
        cita.setFecha(dto.getFecha());
        cita.setHora(dto.getHora());
        cita.setPaciente(paciente);
        cita.setUsuario(usuario);
        cita.setTratamiento(tratamiento);
        cita.setArea(area);

        return CitaViewDTO.fromEntity(citaRepository.save(cita));
    }
}
