package com.example.clinica.DTO;

import com.example.clinica.entity.Gsanguineo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GsanguineoViewDTO {

    private Long id;
    private String tipo;

    public static GsanguineoViewDTO fromEntity(Gsanguineo entity) {
        return new GsanguineoViewDTO(
                entity.getId(),
                entity.getTipo()
        );
    }
}
