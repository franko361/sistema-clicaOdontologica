package com.example.clinica.service;


import com.example.clinica.entity.Archivo;
import com.example.clinica.entity.Historial;
import com.example.clinica.repository.ArchivoRepository;
import com.example.clinica.repository.HistorialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class ArchivoService {

    private final ArchivoRepository archivoRepository;
    private final HistorialRepository historialRepository;

    private final String STORAGE_DIR = System.getProperty("user.home") + File.separator + "archivos_clinica";

    public List<Archivo> getAll() {
        return archivoRepository.findAll();
    }

    public Optional<Archivo> getById(Long id) {
        return archivoRepository.findById(id);
    }

    public void delete(Long id) {
        archivoRepository.findById(id).ifPresent(archivo -> {
            // Borra archivo físico si existe
            if (archivo.getUrl() != null) {
                File file = new File(archivo.getUrl());
                if (file.exists()) {
                    file.delete();
                }
            }
            archivoRepository.deleteById(id);
        });
    }

    public Archivo guardarArchivoFisico(MultipartFile archivo, Long historialId) throws IOException {
        Historial historial = historialRepository.findById(historialId)
                .orElseThrow(() -> new IllegalArgumentException("Historial no encontrado con ID: " + historialId));

        // Asegurarse que el directorio exista
        File dir = new File(STORAGE_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // Guardar archivo en disco
        String originalFileName = archivo.getOriginalFilename();
        String filePath = STORAGE_DIR + File.separator + UUID.randomUUID() + "_" + originalFileName;
        File dest = new File(filePath);
        archivo.transferTo(dest);

        // Guardar metadata
        Archivo nuevo = Archivo.builder()
                .nombre(originalFileName)
                .tipo(archivo.getContentType())
                .url(filePath)
                .historial(historial)
                .build();

        return archivoRepository.save(nuevo);
    }

    public List<Archivo> guardarArchivos(List<MultipartFile> archivos, Historial historial) {
        List<Archivo> lista = new ArrayList<>();
        for (MultipartFile archivo : archivos) {
            try {
                Archivo nuevo = guardarArchivoFisico(archivo, historial.getId());
                lista.add(nuevo);
            } catch (IOException e) {
                throw new RuntimeException("Error al guardar archivo: " + archivo.getOriginalFilename(), e);
            }
        }
        return lista;
    }
}
