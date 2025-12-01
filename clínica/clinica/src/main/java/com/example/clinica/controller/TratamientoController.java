package com.example.clinica.controller;

import com.example.clinica.DTO.TratamientoInputDTO;
import com.example.clinica.DTO.TratamientoViewDTO;
import com.example.clinica.entity.Tratamiento;
import com.example.clinica.service.TratamientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tratamientos")
public class TratamientoController {

    @Autowired
    private TratamientoService tratamientoService;

    @GetMapping
    public List<TratamientoViewDTO> getAllTratamientos() {
        return tratamientoService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TratamientoViewDTO> getTratamientoById(@PathVariable Long id) {
        return tratamientoService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TratamientoViewDTO> createTratamiento(@RequestBody TratamientoInputDTO dto) {
        return ResponseEntity.ok(tratamientoService.saveFromDTO(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TratamientoViewDTO> updateTratamiento(@PathVariable Long id, @RequestBody TratamientoInputDTO dto) {
        if (!tratamientoService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        dto.setId(id);
        return ResponseEntity.ok(tratamientoService.saveFromDTO(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTratamiento(@PathVariable Long id) {
        System.out.println(">> Intentando eliminar tratamiento ID: " + id);
        if (!tratamientoService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        tratamientoService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
