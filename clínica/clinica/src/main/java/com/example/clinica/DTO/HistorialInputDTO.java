package com.example.clinica.DTO;

import com.example.clinica.entity.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialInputDTO {

    private Long id;
    private LocalDate fecha;
    private String descripcion;
    private String prescripcion;

    private Long pacienteId;
    private Long usuarioId;
    private Long areaId;
    private Long tratamientoId;

    public static HistorialInputDTO fromEntity(Historial historial) {
        return new HistorialInputDTO(
                historial.getId(),
                historial.getFecha(),
                historial.getDescripcion(),
                historial.getPrescripcion(),
                historial.getPaciente() != null ? historial.getPaciente().getId() : null,
                historial.getUsuario() != null ? historial.getUsuario().getId() : null,
                historial.getArea() != null ? historial.getArea().getId() : null,
                historial.getTratamiento() != null ? historial.getTratamiento().getId() : null
        );
    }

    public static Historial toEntity(HistorialInputDTO dto, Paciente paciente, Usuario usuario, Area area, Tratamiento tratamiento) {
        return Historial.builder()
                .id(dto.getId())
                .fecha(dto.getFecha())
                .descripcion(dto.getDescripcion())
                .prescripcion(dto.getPrescripcion())
                .paciente(paciente)
                .usuario(usuario)
                .area(area)
                .tratamiento(tratamiento)
                .build();
    }
}
