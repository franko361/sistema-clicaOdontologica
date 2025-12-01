package com.example.clinica.controller;

import com.example.clinica.DTO.HistorialInputDTO;
import com.example.clinica.DTO.HistorialViewDTO;
import com.example.clinica.entity.Archivo;
import com.example.clinica.entity.Historial;
import com.example.clinica.mapper.HistorialMapper;
import com.example.clinica.service.ArchivoService;
import com.example.clinica.service.HistorialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/historiales")
public class HistorialController {

    @Autowired
    private HistorialService historialService;

    @Autowired
    private ArchivoService archivoService;

    @Autowired
    private HistorialMapper historialMapper;

    // Devuelve todos los historiales (entidad completa)
    @GetMapping
    public List<Historial> getAll() {
        return historialService.getAll();
    }

    // Devuelve un historial por ID (entidad completa)
    @GetMapping("/{id}")
    public ResponseEntity<Historial> getById(@PathVariable Long id) {
        return historialService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Devuelve historiales por paciente (entidad completa)
    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Historial>> getHistorialesPorPaciente(@PathVariable Long pacienteId) {
        List<Historial> historiales = historialService.getPorPacienteId(pacienteId);
        return ResponseEntity.ok(historiales);
    }

    // Devuelve historiales por paciente como DTOs (usado por el frontend)
    @GetMapping("/paciente/dto/{pacienteId}")
    public ResponseEntity<List<HistorialViewDTO>> getHistorialesDTOPorPaciente(@PathVariable Long pacienteId) {
        List<Historial> historiales = historialService.getPorPacienteId(pacienteId);
        List<HistorialViewDTO> dtos = historiales.stream()
                .map(HistorialViewDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // 🔹 Crear historial con archivos
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> crear(
            @RequestPart("datos") HistorialInputDTO datos,
            @RequestPart(value = "archivos", required = false) List<MultipartFile> archivos
    ) {
        historialService.crearConArchivos(datos, archivos);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // 🔹 Actualizar historial con archivos
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Historial> actualizarHistorial(
            @PathVariable Long id,
            @RequestPart("datos") HistorialInputDTO dto,
            @RequestPart(value = "archivos", required = false) List<MultipartFile> archivos
    ) {
        return historialService.getById(id).map(existing -> {
            Historial historial = historialMapper.desdeDTO(dto);
            historial.setId(id);

            // Preserva relaciones
            historial.setUsuario(existing.getUsuario());
            historial.setPaciente(existing.getPaciente());
            historial.setArea(existing.getArea());

            historialService.save(historial);

            if (archivos != null && !archivos.isEmpty()) {
                List<Archivo> nuevos = archivoService.guardarArchivos(archivos, historial);
                historial.setArchivoList(nuevos);
            } else {
                historial.setArchivoList(existing.getArchivoList());
            }

            return ResponseEntity.ok(historial);
        }).orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Eliminar historial
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        historialService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 🔹 Devuelve todos los historiales como DTOs
    @GetMapping("/dto")
    public List<HistorialViewDTO> getAllDTO() {
        return historialService.getAll().stream()
                .map(HistorialViewDTO::fromEntity)
                .collect(Collectors.toList());
    }
}

