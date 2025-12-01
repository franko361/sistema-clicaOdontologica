package com.example.clinica.controller;

import com.example.clinica.DTO.AreaInputDTO;
import com.example.clinica.DTO.AreaViewDTO;
import com.example.clinica.entity.Area;
import com.example.clinica.service.AreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/areas")
public class AreaController {

    @Autowired
    private AreaService areaService;

    @GetMapping
    public List<AreaViewDTO> getAll() {
        return areaService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AreaViewDTO> getById(@PathVariable Long id) {
        return areaService.getById(id)
                .map(AreaViewDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AreaViewDTO> create(@RequestBody AreaInputDTO dto) {
        return ResponseEntity.ok(areaService.saveFromDTO(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AreaViewDTO> update(@PathVariable Long id, @RequestBody AreaInputDTO dto) {
        return areaService.getById(id).map(existing -> {
            dto.setId(id);
            return ResponseEntity.ok(areaService.saveFromDTO(dto));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Optional<Area> areaOpt = areaService.getById(id);

        if (areaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Area area = areaOpt.get();

        if (area.getTratamientos() != null && !area.getTratamientos().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .header("X-Error-Message", "No se puede eliminar el área porque tiene tratamientos asignados")
                    .build();
        }

        areaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
