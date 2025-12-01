package com.example.clinica.controller;

import com.example.clinica.DTO.PacienteInputDTO;
import com.example.clinica.DTO.PacienteViewDTO;
import com.example.clinica.entity.Paciente;
import com.example.clinica.repository.PacienteRepository;
import com.example.clinica.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public List<PacienteViewDTO> listarActivos() {
        return pacienteService.getActivos();
    }

    @GetMapping("/todos")
    public List<PacienteViewDTO> getAllPacientes() {
        return pacienteService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteViewDTO> getPacienteById(@PathVariable Long id) {
        return pacienteService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PacienteViewDTO> createPaciente(@RequestBody PacienteInputDTO dto) {
        try {
            PacienteViewDTO saved = pacienteService.save(dto);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteViewDTO> updatePaciente(@PathVariable Long id, @RequestBody PacienteInputDTO dto) {
        if (!pacienteService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        try {
            PacienteViewDTO updated = pacienteService.update(id, dto);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}/reactivar")
    public ResponseEntity<?> reactivarPaciente(@PathVariable Long id) {
        boolean success = pacienteService.reactivate(id);
        return success ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> desactivarPaciente(@PathVariable Long id) {
        boolean success = pacienteService.deactivate(id);
        return success ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
