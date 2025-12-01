package com.example.clinica.controller;

import com.example.clinica.DTO.GsanguineoInputDTO;
import com.example.clinica.DTO.GsanguineoViewDTO;
import com.example.clinica.entity.Gsanguineo;
import com.example.clinica.service.GsanguineoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gsanguineos")
public class GsanguineoController {

    @Autowired
    private GsanguineoService gsanguineoService;

    @GetMapping
    public List<GsanguineoViewDTO> getAll() {
        return gsanguineoService.getAll().stream()
                .map(GsanguineoViewDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GsanguineoViewDTO> getById(@PathVariable Long id) {
        return gsanguineoService.getById(id)
                .map(GsanguineoViewDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public GsanguineoViewDTO create(@RequestBody GsanguineoInputDTO dto) {
        Gsanguineo saved = gsanguineoService.save(dto.toEntity());
        return GsanguineoViewDTO.fromEntity(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GsanguineoViewDTO> update(@PathVariable Long id, @RequestBody GsanguineoInputDTO dto) {
        return gsanguineoService.getById(id).map(existing -> {
            Gsanguineo toUpdate = dto.toEntity();
            toUpdate.setId(id);
            Gsanguineo updated = gsanguineoService.save(toUpdate);
            return ResponseEntity.ok(GsanguineoViewDTO.fromEntity(updated));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gsanguineoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
