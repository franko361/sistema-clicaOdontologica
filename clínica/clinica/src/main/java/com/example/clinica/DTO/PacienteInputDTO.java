package com.example.clinica.DTO;

import com.example.clinica.entity.Gsanguineo;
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
public class PacienteInputDTO {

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
    private boolean activo;

    public static PacienteInputDTO fromEntity(Paciente paciente) {
        return PacienteInputDTO.builder()
                .id(paciente.getId())
                .nombres(paciente.getNombres())
                .apellidos(paciente.getApellidos())
                .dni(paciente.getDni())
                .fechaNacimiento(paciente.getFechaNacimiento())
                .direccion(paciente.getDireccion())
                .telefono(paciente.getTelefono())
                .correo(paciente.getCorreo())
                .alergias(paciente.getAlergias())
                .grupoSanguineoId(
                        paciente.getGsanguineo() != null ? paciente.getGsanguineo().getId() : null
                )
                .activo(paciente.isActivo())
                .build();
    }

    public Paciente toEntity(Gsanguineo gsanguineo) {
        Paciente.PacienteBuilder builder = Paciente.builder()
                .nombres(this.nombres)
                .apellidos(this.apellidos)
                .dni(this.dni)
                .fechaNacimiento(this.fechaNacimiento)
                .direccion(this.direccion)
                .telefono(this.telefono)
                .correo(this.correo)
                .alergias(this.alergias)
                .gsanguineo(gsanguineo)
                .activo(this.activo);

        if (this.id != null) {
            builder.id(this.id);
        }

        return builder.build();
    }
}
