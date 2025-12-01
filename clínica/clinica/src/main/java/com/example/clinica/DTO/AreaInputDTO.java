package com.example.clinica.DTO;

import com.example.clinica.entity.Area;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AreaInputDTO {

    private Long id;
    private String nombre;

    public static AreaInputDTO fromEntity(Area area) {
        return AreaInputDTO.builder()
                .id(area.getId())
                .nombre(area.getNombre())
                .build();
    }

    public Area toEntity() {
        return Area.builder()
                .id(this.id)
                .nombre(this.nombre)
                .build();
    }
}
