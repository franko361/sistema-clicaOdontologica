package com.example.clinica;


import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.example.clinica.DTO.UsuarioInputDTO;
import com.example.clinica.DTO.UsuarioViewDTO;
import com.example.clinica.entity.Rol;
import com.example.clinica.entity.Usuario;
import com.example.clinica.repository.RolRepository;
import com.example.clinica.repository.UsuarioRepository;
import com.example.clinica.service.UsuarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
@ExtendWith(MockitoExtension.class)


public class UsuarioServiceTest {

    @Mock private UsuarioRepository usuarioRepository;
    @Mock private RolRepository rolRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Rol rol;
    private Usuario usuario;

    @BeforeEach
    void setup() {
        rol = new Rol(); rol.setId(1L); rol.setTipo("ADMINISTRADOR");
        usuario = Usuario.builder()
                .id(1L)
                .nombres("Juan")
                .apellidos("Perez")
                .usuario("juan123")
                .contrasena("1234")
                .telefono("999999999")
                .rol(rol)
                .build();
    }

    @Test
    void testCRUDUsuario() {
        // --- Crear ---
        UsuarioInputDTO dtoCrear = UsuarioInputDTO.builder()
                .nombres("Maria")
                .apellidos("Lopez")
                .usuario("maria123")
                .contrasena("abcd")
                .telefono("888888888")
                .rolId(1L)
                .build();

        when(rolRepository.findById(1L)).thenReturn(Optional.of(rol));
        when(usuarioRepository.save(any())).thenAnswer(invocation -> {
            Usuario u = invocation.getArgument(0);
            u.setId(2L); // simula ID generado
            return u;
        });

        UsuarioViewDTO creado = usuarioService.saveFromDTO(dtoCrear);
        assertNotNull(creado.getId());
        assertEquals("Maria", creado.getNombres());

        // --- Leer ---
        when(usuarioRepository.findById(2L)).thenReturn(Optional.of(usuario));
        Optional<Usuario> leido = usuarioService.getById(2L);
        assertTrue(leido.isPresent());
        assertEquals(usuario.getId(), leido.get().getId());

        // --- Actualizar ---
        UsuarioInputDTO dtoEditar = UsuarioInputDTO.builder()
                .id(2L)
                .nombres("Maria Updated")
                .apellidos("Lopez")
                .usuario("maria123")
                .contrasena("abcd")
                .telefono("888888888")
                .rolId(1L)
                .build();

        when(usuarioRepository.findById(2L)).thenReturn(Optional.of(usuario));

        UsuarioViewDTO editado = usuarioService.saveFromDTO(dtoEditar);
        assertEquals("Maria Updated", editado.getNombres());

        // --- Eliminar ---
        doNothing().when(usuarioRepository).deleteById(2L);
        usuarioService.delete(2L);
        verify(usuarioRepository, times(1)).deleteById(2L);
    }
}
