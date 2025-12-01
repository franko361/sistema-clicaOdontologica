package com.example.clinica.service;

import com.example.clinica.DTO.DashboardViewDTO;
import com.example.clinica.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;

@RequiredArgsConstructor
@Service
public class DashboardService {

    private final PacienteRepository pacienteRepo;
    private final UsuarioRepository usuarioRepo;
    private final CitaRepository citaRepo;
    private final TratamientoRepository tratamientoRepo;
    private final AreaRepository areaRepo;

    public DashboardViewDTO obtenerResumen() {
        LocalDate hoy = LocalDate.now();
        LocalDate hace30dias = hoy.minusDays(30);
        YearMonth mesActual = YearMonth.now();

        return DashboardViewDTO.builder()
                .totalPacientes(pacienteRepo.count())
                .nuevosPacientes(pacienteRepo.countByFechaNacimientoAfter(hace30dias)) // o usa una fecha de creación si la tienes
                .citasHoy(citaRepo.countByFecha(hoy))
                .citasMes(citaRepo.countByFechaEntre(mesActual.atDay(1), mesActual.atEndOfMonth().plusDays(1)))
                .totalOdontologos(usuarioRepo.countByRolTipo("Odontólogo"))
                .totalAsistentes(usuarioRepo.countByRolTipo("Asistente"))
                .totalTratamientos(tratamientoRepo.count())
                .totalEspecialidades(areaRepo.count())
                .build();
    }
}
