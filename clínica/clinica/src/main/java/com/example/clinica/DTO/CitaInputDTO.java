package com.example.clinica.DTO;

import com.example.clinica.entity.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaInputDTO {

    private Long id;
    private LocalDate fecha;
    private LocalTime hora;
    private Long pacienteId;
    private Long usuarioId;
    private Long tratamientoId;
    private Long areaId;

    public static CitaInputDTO fromEntity(Cita cita) {
        return CitaInputDTO.builder()
                .id(cita.getId())
                .fecha(cita.getFecha())
                .hora(cita.getHora())
                .pacienteId(cita.getPaciente() != null ? cita.getPaciente().getId() : null)
                .usuarioId(cita.getUsuario() != null ? cita.getUsuario().getId() : null)
                .tratamientoId(cita.getTratamiento() != null ? cita.getTratamiento().getId() : null)
                .areaId(cita.getArea() != null ? cita.getArea().getId() : null)
                .build();
    }

    public Cita toEntity(Paciente paciente, Usuario usuario, Tratamiento tratamiento, Area area) {
        return Cita.builder()
                .id(this.id)
                .fecha(this.fecha)
                .hora(this.hora)
                .paciente(paciente)
                .usuario(usuario)
                .tratamiento(tratamiento)
                .area(area)
                .build();
    }
    }

