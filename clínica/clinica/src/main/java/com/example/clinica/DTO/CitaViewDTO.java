package com.example.clinica.DTO;

import com.example.clinica.entity.Cita;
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
public class CitaViewDTO {

    private Long id;
    private LocalDate fecha;
    private LocalTime hora;

    private String pacienteNombres;
    private String usuarioNombres;
    private String odontologoNombre;
    private String tratamientoNombre;
    private String areaNombre;
    private String especialidad;

    private Long pacienteId;
    private Long usuarioId;
    private Long tratamientoId;
    private Long areaId;
    private Long odontologoId;

    public static CitaViewDTO fromEntity(Cita cita) {
        return CitaViewDTO.builder()
                .id(cita.getId())
                .fecha(cita.getFecha())
                .hora(cita.getHora())
                .pacienteNombres(cita.getPaciente() != null
                        ? cita.getPaciente().getNombres() + " " + cita.getPaciente().getApellidos()
                        : null)
                .usuarioNombres(cita.getUsuario() != null
                        ? cita.getUsuario().getNombres() + " " + cita.getUsuario().getApellidos()
                        : null)
                .odontologoNombre(cita.getUsuario() != null
                        ? cita.getUsuario().getNombres() + " " + cita.getUsuario().getApellidos()
                        : null)
                .tratamientoNombre(cita.getTratamiento() != null
                        ? cita.getTratamiento().getNombre()
                        : null)
                .areaNombre(cita.getArea() != null
                        ? cita.getArea().getNombre()
                        : null)
                .especialidad(cita.getArea() != null
                        ? cita.getArea().getNombre()
                        : null)
                .pacienteId(cita.getPaciente() != null ? cita.getPaciente().getId() : null)
                .usuarioId(cita.getUsuario() != null ? cita.getUsuario().getId() : null)
                .odontologoId(cita.getUsuario() != null ? cita.getUsuario().getId() : null)
                .tratamientoId(cita.getTratamiento() != null ? cita.getTratamiento().getId() : null)
                .areaId(cita.getArea() != null ? cita.getArea().getId() : null)
                .build();
    }
}

