package com.example.clinica.DTO;

import com.example.clinica.entity.Historial;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialViewDTO {

    private Long id;
    private LocalDate fecha;
    private String descripcion;
    private String prescripcion;

    private String pacienteNombre;
    private String usuarioNombre;
    private String areaNombre;
    private String tratamientoNombre;

    private Long usuarioId;
    private Long areaId;
    private Long tratamientoId;

    private List<ArchivoViewDTO> archivos;

    public static HistorialViewDTO fromEntity(Historial h) {
        return HistorialViewDTO.builder()
                .id(h.getId())
                .fecha(h.getFecha())
                .descripcion(h.getDescripcion())
                .prescripcion(h.getPrescripcion())
                .pacienteNombre(h.getPaciente() != null ? h.getPaciente().getNombres() + " " + h.getPaciente().getApellidos() : null)
                .usuarioNombre(h.getUsuario() != null ? h.getUsuario().getNombres() + " " + h.getUsuario().getApellidos() : null)
                .areaNombre(h.getArea() != null ? h.getArea().getNombre() : null)
                .tratamientoNombre(h.getTratamiento() != null ? h.getTratamiento().getNombre() : null)
                .usuarioId(h.getUsuario() != null ? h.getUsuario().getId() : null)
                .areaId(h.getArea() != null ? h.getArea().getId() : null)
                .tratamientoId(h.getTratamiento() != null ? h.getTratamiento().getId() : null)
                .archivos(
                        h.getArchivoList() != null
                                ? h.getArchivoList().stream()
                                .map(ArchivoViewDTO::fromEntity)
                                .collect(Collectors.toList())
                                : new ArrayList<>()
                )
                .build();
    }
}
