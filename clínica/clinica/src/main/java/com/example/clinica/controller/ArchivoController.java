package com.example.clinica.controller;

import com.example.clinica.DTO.ArchivoViewDTO;
import com.example.clinica.entity.Archivo;
import com.example.clinica.service.ArchivoService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/archivos")
@RequiredArgsConstructor
public class ArchivoController {

    private final ArchivoService archivoService;

    @GetMapping
    public List<ArchivoViewDTO> listAll() {
        return archivoService.getAll().stream()
                .map(ArchivoViewDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArchivoViewDTO> getById(@PathVariable Long id) {
        return archivoService.getById(id)
                .map(archivo -> ResponseEntity.ok(ArchivoViewDTO.fromEntity(archivo)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/subir")
    public ResponseEntity<?> subirArchivo(
            @RequestParam("archivo") MultipartFile archivo,
            @RequestParam("historialId") Long historialId
    ) {
        try {
            Archivo saved = archivoService.guardarArchivoFisico(archivo, historialId);
            return ResponseEntity.ok(ArchivoViewDTO.fromEntity(saved));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        archivoService.delete(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/descargar/{id}")
    public ResponseEntity<Resource> descargarArchivo(@PathVariable Long id) {
        Archivo archivo = archivoService.getById(id).orElse(null);
        if (archivo == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            Path path = Paths.get(archivo.getUrl());
            Resource resource = new UrlResource(path.toUri());

            String contentType = archivo.getTipo();
            if (contentType == null) contentType = "application/octet-stream";

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + archivo.getNombre() + "\"")
                    .body(resource);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }


}
