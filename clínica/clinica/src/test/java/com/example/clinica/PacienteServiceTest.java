package com.example.clinica;

import com.example.clinica.DTO.PacienteInputDTO;
import com.example.clinica.DTO.PacienteViewDTO;
import com.example.clinica.entity.Gsanguineo;
import com.example.clinica.entity.Paciente;
import com.example.clinica.repository.GsanguineoRepository;
import com.example.clinica.repository.PacienteRepository;
import com.example.clinica.service.PacienteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)


public class PacienteServiceTest {

    @InjectMocks
    private PacienteService pacienteService;

    @Mock
    private PacienteRepository pacienteRepository;

    @Mock
    private GsanguineoRepository gsanguineoRepository;

    private Gsanguineo gsanguineo;
    private Paciente paciente;
    private PacienteInputDTO dtoCrear;

    @BeforeEach
    void setup() {
        // Crear entidad de prueba
        gsanguineo = Gsanguineo.builder()
                .id(1L)
                .tipo("O+")
                .build();

        paciente = Paciente.builder()
                .id(1L)
                .nombres("Juan")
                .apellidos("Perez")
                .dni("12345678")
                .fechaNacimiento(LocalDate.of(1990,1,1))
                .direccion("Av Test 123")
                .telefono("999999999")
                .correo("juan@test.com")
                .alergias("Ninguna")
                .gsanguineo(gsanguineo)
                .activo(true)
                .build();

        dtoCrear = PacienteInputDTO.builder()
                .nombres("Juan")
                .apellidos("Perez")
                .dni("12345678")
                .fechaNacimiento(LocalDate.of(1990,1,1))
                .direccion("Av Test 123")
                .telefono("999999999")
                .correo("juan@test.com")
                .alergias("Ninguna")
                .grupoSanguineoId(1L)
                .activo(true)
                .build();
    }

    @Test
    void testCRUDPaciente() {
        // Mock para grupo sanguíneo
        when(gsanguineoRepository.findById(1L)).thenReturn(Optional.of(gsanguineo));

        // Crear paciente
        when(pacienteRepository.save(any(Paciente.class))).thenAnswer(invocation -> {
            Paciente p = invocation.getArgument(0);
            p.setId(1L); // Simular ID generado
            return p;
        });

        PacienteViewDTO creado = pacienteService.save(dtoCrear);
        assertNotNull(creado);
        assertEquals("Juan", creado.getNombres());
        verify(pacienteRepository, times(1)).save(any(Paciente.class));

        // Leer paciente por ID
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        Optional<PacienteViewDTO> encontrado = pacienteService.getById(1L);
        assertTrue(encontrado.isPresent());
        assertEquals("Juan", encontrado.get().getNombres());

        // Actualizar paciente
        dtoCrear.setNombres("Juan Actualizado");
        PacienteViewDTO actualizado = pacienteService.update(1L, dtoCrear);
        assertEquals("Juan Actualizado", actualizado.getNombres());
        verify(pacienteRepository, times(2)).save(any(Paciente.class)); // 1er save + update

        // Desactivar paciente
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        boolean desactivado = pacienteService.deactivate(1L);
        assertTrue(desactivado);
        assertFalse(paciente.isActivo());
        verify(pacienteRepository, times(3)).save(any(Paciente.class)); // incluir desactivar

        // Reactivar paciente
        paciente.setActivo(false); // simular estado previo
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        boolean reactivado = pacienteService.reactivate(1L);
        assertTrue(reactivado);
        assertTrue(paciente.isActivo());
        verify(pacienteRepository, times(4)).save(any(Paciente.class));
    }
}
