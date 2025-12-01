package com.example.clinica.controller;

import com.example.clinica.DTO.UsuarioInputDTO;
import com.example.clinica.DTO.UsuarioViewDTO;
import com.example.clinica.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public List<UsuarioViewDTO> listAll() {
        return usuarioService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioViewDTO> getById(@PathVariable Long id) {
        return usuarioService.getById(id)
                .map(UsuarioViewDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UsuarioViewDTO> create(@RequestBody UsuarioInputDTO dto) {
        return ResponseEntity.ok(usuarioService.saveFromDTO(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioViewDTO> update(@PathVariable Long id, @RequestBody UsuarioInputDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(usuarioService.saveFromDTO(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/odontologos")
    public List<UsuarioViewDTO> listarOdontologos() {
        return usuarioService.obtenerPorRolId(2L);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT) // 409
                .body("No se puede eliminar este usuario porque tiene citas asignadas.");
    }
}
