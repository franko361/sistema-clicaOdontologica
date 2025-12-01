package com.example.clinica.DTO;

import com.example.clinica.entity.Archivo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArchivoViewDTO {

    private Long id;
    private String nombre;
    private String tipo;
    private String url;
    private Long historialId;


    public static ArchivoViewDTO fromEntity(Archivo archivo) {
        return ArchivoViewDTO.builder()
                .id(archivo.getId())
                .nombre(archivo.getNombre())
                .tipo(archivo.getTipo())
                .url(archivo.getUrl())
                .historialId(archivo.getHistorial() != null ? archivo.getHistorial().getId() : null)
                .build();
    }
}
