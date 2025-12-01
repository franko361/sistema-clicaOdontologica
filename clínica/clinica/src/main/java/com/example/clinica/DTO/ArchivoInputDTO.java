package com.example.clinica.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArchivoInputDTO {

    private String nombre;
    private String tipo;
    private String url;
    private Long historialId;

}
