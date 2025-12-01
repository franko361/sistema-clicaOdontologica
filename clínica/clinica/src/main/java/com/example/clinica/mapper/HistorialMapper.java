package com.example.clinica.mapper;

import com.example.clinica.DTO.HistorialInputDTO;
import com.example.clinica.entity.*;
import org.springframework.stereotype.Component;

@Component
public class HistorialMapper {

    public Historial desdeDTO(HistorialInputDTO dto) {
        Historial historial = new Historial();
        historial.setId(dto.getId());
        historial.setFecha(dto.getFecha());
        historial.setDescripcion(dto.getDescripcion());
        historial.setPrescripcion(dto.getPrescripcion());

        // Relación con Área
        Area area = new Area();
        area.setId(dto.getAreaId());
        historial.setArea(area);

        // Relación con Paciente
        Paciente paciente = new Paciente();
        paciente.setId(dto.getPacienteId());
        historial.setPaciente(paciente);

        // Relación con Usuario
        Usuario usuario = new Usuario();
        usuario.setId(dto.getUsuarioId());
        historial.setUsuario(usuario);

        // Relación con Tratamiento (nuevo)
        if (dto.getTratamientoId() != null) {
            Tratamiento tratamiento = new Tratamiento();
            tratamiento.setId(dto.getTratamientoId());
            historial.setTratamiento(tratamiento);
        }

        return historial;
    }

}
