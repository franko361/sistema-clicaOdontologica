package com.example.clinica.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardViewDTO {

    private long totalPacientes;
    private long nuevosPacientes;
    private long citasHoy;
    private long citasMes;
    private long totalOdontologos;
    private long totalAsistentes;
    private long totalTratamientos;
    private long totalEspecialidades;
}
