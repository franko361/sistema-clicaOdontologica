package com.example.clinica.controller;

import com.example.clinica.DTO.RolInputDTO;
import com.example.clinica.DTO.RolViewDTO;
import com.example.clinica.entity.Rol;
import com.example.clinica.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/roles")
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping
    public List<RolViewDTO> getAllRoles() {
        return rolService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolViewDTO> getRolById(@PathVariable Long id) {
        return rolService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RolViewDTO> createRol(@RequestBody RolInputDTO dto) {
        return ResponseEntity.ok(rolService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RolViewDTO> updateRol(@PathVariable Long id, @RequestBody RolInputDTO dto) {
        if (!rolService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        dto.setId(id);
        return ResponseEntity.ok(rolService.save(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRol(@PathVariable Long id) {
        if (rolService.existsById(id)) {
            rolService.delete(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
