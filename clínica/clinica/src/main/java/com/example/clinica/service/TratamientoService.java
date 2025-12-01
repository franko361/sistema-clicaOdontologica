package com.example.clinica.service;

import com.example.clinica.DTO.TratamientoInputDTO;
import com.example.clinica.DTO.TratamientoViewDTO;
import com.example.clinica.entity.Area;
import com.example.clinica.entity.Paciente;
import com.example.clinica.entity.Tratamiento;
import com.example.clinica.repository.AreaRepository;
import com.example.clinica.repository.PacienteRepository;
import com.example.clinica.repository.TratamientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TratamientoService {

    @Autowired
    private TratamientoRepository tratamientoRepository;

    @Autowired
    private AreaRepository areaRepository;

    public List<TratamientoViewDTO> getAll() {
        return tratamientoRepository.findAll()
                .stream()
                .map(TratamientoViewDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public Optional<TratamientoViewDTO> getById(Long id) {
        return tratamientoRepository.findById(id)
                .map(TratamientoViewDTO::fromEntity);
    }

    public TratamientoViewDTO saveFromDTO(TratamientoInputDTO dto) {
        Area area = areaRepository.findById(dto.getAreaId())
                .orElseThrow(() -> new RuntimeException("Área no encontrada con ID: " + dto.getAreaId()));

        // Paciente eliminado del flujo
        Tratamiento tratamiento = dto.toEntity(area); // nuevo método sin paciente
        return TratamientoViewDTO.fromEntity(tratamientoRepository.save(tratamiento));
    }

    @Transactional
    public void delete(Long id) {
        Tratamiento tratamiento = tratamientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tratamiento no encontrado con ID: " + id));

        Area area = tratamiento.getArea();
        if (area != null) {
            area.getTratamientos().remove(tratamiento); // ← clave
        }

        tratamientoRepository.delete(tratamiento);
        System.out.println("✅ Tratamiento eliminado");
    }


    public boolean existsById(Long id) {
        return tratamientoRepository.existsById(id);
    }
}
