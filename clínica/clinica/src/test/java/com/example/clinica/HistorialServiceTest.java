package com.example.clinica;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.example.clinica.DTO.HistorialInputDTO;
import com.example.clinica.entity.*;
import com.example.clinica.repository.*;
import com.example.clinica.service.ArchivoService;
import com.example.clinica.service.HistorialService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.*;

@ExtendWith(MockitoExtension.class)


public class HistorialServiceTest {

    @Mock private HistorialRepository historialRepository;
    @Mock private UsuarioRepository usuarioRepository;
    @Mock private PacienteRepository pacienteRepository;
    @Mock private AreaRepository areaRepository;
    @Mock private TratamientoRepository tratamientoRepository;
    @Mock private ArchivoService archivoService;

    @InjectMocks
    private HistorialService historialService;

    private Usuario usuario;
    private Paciente paciente;
    private Area area;
    private Tratamiento tratamiento;

    @BeforeEach
    void setup() {
        usuario = new Usuario(); usuario.setId(1L);
        paciente = new Paciente(); paciente.setId(2L);
        area = new Area(); area.setId(3L);
        tratamiento = new Tratamiento(); tratamiento.setId(4L);
    }

    @Test
    void testCRUDHistorial() {
        // --- Crear ---
        HistorialInputDTO dtoCrear = HistorialInputDTO.builder()
                .fecha(LocalDate.of(2025, 10, 27))
                .descripcion("Consulta inicial")
                .prescripcion("Paracetamol")
                .usuarioId(1L)
                .pacienteId(2L)
                .areaId(3L)
                .tratamientoId(4L)
                .build();

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(pacienteRepository.findById(2L)).thenReturn(Optional.of(paciente));
        when(areaRepository.findById(3L)).thenReturn(Optional.of(area));
        when(tratamientoRepository.findById(4L)).thenReturn(Optional.of(tratamiento));
        when(historialRepository.save(any(Historial.class))).thenAnswer(invocation -> {
            Historial h = invocation.getArgument(0);
            h.setId(100L);
            return h;
        });

        historialService.crearConArchivos(dtoCrear, null);

        // --- Leer ---
        Historial historialGuardado = Historial.builder()
                .id(100L)
                .fecha(dtoCrear.getFecha())
                .descripcion(dtoCrear.getDescripcion())
                .prescripcion(dtoCrear.getPrescripcion())
                .usuario(usuario)
                .paciente(paciente)
                .area(area)
                .tratamiento(tratamiento)
                .build();

        when(historialRepository.findById(100L)).thenReturn(Optional.of(historialGuardado));
        Optional<Historial> leido = historialService.getById(100L);
        assertTrue(leido.isPresent());
        assertEquals("Consulta inicial", leido.get().getDescripcion());

        // --- Actualizar ---
        HistorialInputDTO dtoEditar = HistorialInputDTO.builder()
                .id(100L)
                .fecha(LocalDate.of(2025, 10, 28))
                .descripcion("Consulta actualizada")
                .prescripcion("Ibuprofeno")
                .usuarioId(1L)
                .pacienteId(2L)
                .areaId(3L)
                .tratamientoId(4L)
                .build();

        when(historialRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        Historial historialActualizado = HistorialInputDTO.toEntity(dtoEditar, paciente, usuario, area, tratamiento);
        Historial guardado = historialService.save(historialActualizado);
        assertEquals("Consulta actualizada", guardado.getDescripcion());
        assertEquals("Ibuprofeno", guardado.getPrescripcion());

        // --- Eliminar ---
        doNothing().when(historialRepository).deleteById(100L);
        historialService.delete(100L);
        verify(historialRepository, times(1)).deleteById(100L);
    }
}
