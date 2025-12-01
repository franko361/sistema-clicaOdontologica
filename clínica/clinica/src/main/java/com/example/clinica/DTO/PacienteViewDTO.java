package com.example.clinica.DTO;

import com.example.clinica.entity.Paciente;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PacienteViewDTO {

    private Long id;
    private String nombres;
    private String apellidos;
    private String dni;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String telefono;
    private String correo;
    private String alergias;
    private Long grupoSanguineoId;
    private String grupoSanguineoNombre;
    private boolean activo;

    public static PacienteViewDTO fromEntity(Paciente paciente) {
        return PacienteViewDTO.builder()
                .id(paciente.getId())
                .nombres(paciente.getNombres())
                .apellidos(paciente.getApellidos())
                .dni(paciente.getDni())
                .fechaNacimiento(paciente.getFechaNacimiento())
                .direccion(paciente.getDireccion())
                .telefono(paciente.getTelefono())
                .correo(paciente.getCorreo())
                .alergias(paciente.getAlergias())
                .grupoSanguineoId(paciente.getGsanguineo() != null ? paciente.getGsanguineo().getId() : null)
                .grupoSanguineoNombre(paciente.getGsanguineo() != null ? paciente.getGsanguineo().getTipo() : null)
                .activo(paciente.isActivo())
                .build();
    }
}
