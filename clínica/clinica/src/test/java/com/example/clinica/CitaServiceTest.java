package com.example.clinica;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.example.clinica.DTO.CitaInputDTO;
import com.example.clinica.DTO.CitaViewDTO;
import com.example.clinica.entity.*;
import com.example.clinica.repository.*;
import com.example.clinica.service.CitaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
@ExtendWith(MockitoExtension.class)


public class CitaServiceTest {


    @Mock private CitaRepository citaRepository;
    @Mock private UsuarioRepository usuarioRepository;
    @Mock private PacienteRepository pacienteRepository;
    @Mock private TratamientoRepository tratamientoRepository;
    @Mock private AreaRepository areaRepository;

    @InjectMocks
    private CitaService citaService;

    private Paciente paciente;
    private Usuario usuario;
    private Tratamiento tratamiento;
    private Area area;

    @BeforeEach
    void setup() {
        paciente = new Paciente(); paciente.setId(1L);
        usuario = new Usuario(); usuario.setId(2L);
        tratamiento = new Tratamiento(); tratamiento.setId(3L);
        area = new Area(); area.setId(4L);
    }

    @Test
    void testCRUDCita() {

        // --- Crear ---
        CitaInputDTO dtoCrear = CitaInputDTO.builder()
                .fecha(LocalDate.of(2025,10,27))
                .hora(LocalTime.of(10,0))
                .pacienteId(1L)
                .usuarioId(2L)
                .tratamientoId(3L)
                .areaId(4L)
                .build();

        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        when(usuarioRepository.findById(2L)).thenReturn(Optional.of(usuario));
        when(tratamientoRepository.findById(3L)).thenReturn(Optional.of(tratamiento));
        when(areaRepository.findById(4L)).thenReturn(Optional.of(area));

        when(citaRepository.save(any())).thenAnswer(invocation -> {
            Cita c = invocation.getArgument(0);
            c.setId(100L); // Simular ID generado
            return c;
        });

        CitaViewDTO creado = citaService.saveFromDTO(dtoCrear);
        assertNotNull(creado.getId());
        assertEquals(1L, creado.getPacienteId());

        // --- Leer ---
        Cita citaGuardada = new Cita();
        citaGuardada.setId(100L);
        citaGuardada.setPaciente(paciente);
        citaGuardada.setUsuario(usuario);
        citaGuardada.setTratamiento(tratamiento);
        citaGuardada.setArea(area);
        citaGuardada.setFecha(dtoCrear.getFecha());
        citaGuardada.setHora(dtoCrear.getHora());

        when(citaRepository.findByIdConRelaciones(100L)).thenReturn(Optional.of(citaGuardada));

        Optional<Cita> leida = citaService.getById(100L);
        assertTrue(leida.isPresent());
        assertEquals(100L, leida.get().getId());

        // --- Actualizar ---
        CitaInputDTO dtoEditar = CitaInputDTO.builder()
                .id(100L)
                .fecha(LocalDate.of(2025,10,28))
                .hora(LocalTime.of(11,0))
                .pacienteId(1L)
                .usuarioId(2L)
                .tratamientoId(3L)
                .areaId(4L)
                .build();

        when(citaRepository.findById(100L)).thenReturn(Optional.of(citaGuardada));

        CitaViewDTO editado = citaService.saveFromDTO(dtoEditar);
        assertEquals(dtoEditar.getFecha(), editado.getFecha());
        assertEquals(dtoEditar.getHora(), editado.getHora());

        // --- Eliminar ---
        doNothing().when(citaRepository).deleteById(100L);
        citaService.delete(100L);
        verify(citaRepository, times(1)).deleteById(100L);
    }

}
