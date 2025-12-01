package com.example.clinica.service;

import com.example.clinica.DTO.HistorialInputDTO;
import com.example.clinica.entity.*;
import com.example.clinica.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HistorialService {

    private final HistorialRepository historialRepository;
    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final AreaRepository areaRepository;
    private final TratamientoRepository tratamientoRepository;
    private final ArchivoService archivoService;

    public List<Historial> getPorPacienteId(Long pacienteId) {
        return historialRepository.findByPacienteId(pacienteId);
    }

    public List<Historial> getAll() {
        return historialRepository.findAll();
    }

    public Optional<Historial> getById(Long id) {
        return historialRepository.findById(id);
    }

    public Historial save(Historial historial) {
        return historialRepository.save(historial);
    }

    public void delete(Long id) {
        historialRepository.deleteById(id);
    }

    @Transactional
    public void crearConArchivos(HistorialInputDTO dto, List<MultipartFile> archivos) {
        Usuario doctor = usuarioRepository.findById(dto.getUsuarioId()).orElseThrow();
        Paciente paciente = pacienteRepository.findById(dto.getPacienteId()).orElseThrow();
        Area area = areaRepository.findById(dto.getAreaId()).orElseThrow();
        Tratamiento tratamiento = tratamientoRepository.findById(dto.getTratamientoId()).orElseThrow();

        Historial historial = Historial.builder()
                .fecha(dto.getFecha())
                .descripcion(dto.getDescripcion())
                .prescripcion(dto.getPrescripcion())
                .usuario(doctor)
                .paciente(paciente)
                .area(area)
                .tratamiento(tratamiento)
                .build();

        historialRepository.save(historial);

        if (archivos != null && !archivos.isEmpty()) {
            for (MultipartFile archivo : archivos) {
                try {
                    archivoService.guardarArchivoFisico(archivo, historial.getId());
                } catch (IOException e) {
                    throw new RuntimeException("Error al guardar archivo: " + archivo.getOriginalFilename(), e);
                }
            }
        }
    }
}
