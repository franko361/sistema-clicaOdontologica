package com.example.clinica.controller;

import com.example.clinica.DTO.CitaInputDTO;
import com.example.clinica.DTO.CitaViewDTO;
import com.example.clinica.entity.Cita;
import com.example.clinica.entity.Usuario;
import com.example.clinica.service.CitaService;
import com.example.clinica.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public List<CitaViewDTO> getAll() {
        return citaService.getAllDTOs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaViewDTO> getById(@PathVariable Long id) {
        return citaService.getById(id)
                .map(CitaViewDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<CitaViewDTO>> getByUsuarioId(@PathVariable Long usuarioId) {
        List<CitaViewDTO> citas = citaService.getByUsuarioId(usuarioId)
                .stream()
                .map(CitaViewDTO::fromEntity)
                .collect(Collectors.toList());
        if (citas.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(citas);
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<CitaViewDTO>> getByPacienteId(@PathVariable Long pacienteId) {
        List<CitaViewDTO> citas = citaService.getByPacienteId(pacienteId)
                .stream()
                .map(CitaViewDTO::fromEntity)
                .collect(Collectors.toList());
        if (citas.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(citas);
    }

    @GetMapping("/mis-citas")
    public ResponseEntity<List<CitaViewDTO>> getCitasDelOdontologoAutenticado(Authentication authentication) {
        try {
            String username = authentication.getName();
            Optional<Usuario> usuario = usuarioService.findByUsuario(username);

            if (usuario.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            List<CitaViewDTO> citas = citaService.getByUsuarioId(usuario.get().getId())
                    .stream()
                    .map(CitaViewDTO::fromEntity)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(citas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<CitaViewDTO> create(@RequestBody CitaInputDTO dto) {
        return ResponseEntity.ok(citaService.saveFromDTO(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CitaViewDTO> update(@PathVariable Long id, @RequestBody CitaInputDTO dto) {
        return citaService.getById(id).map(existing -> {
            dto.setId(id);
            return ResponseEntity.ok(citaService.saveFromDTO(dto));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        citaService.delete(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/agenda")
    public ResponseEntity<List<CitaViewDTO>> getAgenda(Authentication authentication) {
        try {
            String username = authentication.getName();
            Optional<Usuario> optionalUsuario = usuarioService.findByUsuario(username);

            if (optionalUsuario.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            Usuario usuario = optionalUsuario.get();
            String rolTipo = usuario.getRol().getTipo().toUpperCase();

            List<CitaViewDTO> citas;

            if (rolTipo.equals("ADMINISTRADOR") || rolTipo.equals("ASISTENTE")) {
                citas = citaService.getAllDTOs();
            } else {
                citas = citaService.getByUsuarioId(usuario.getId())
                        .stream()
                        .map(CitaViewDTO::fromEntity)
                        .collect(Collectors.toList());
            }

            return ResponseEntity.ok(citas);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

