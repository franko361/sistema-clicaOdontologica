package com.example.clinica.DTO;

import com.example.clinica.entity.Area;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AreaViewDTO {

    private Long id;
    private String nombre;
    private List<TratamientoViewDTO> tratamientos;

    public static AreaViewDTO fromEntity(Area area) {
        return AreaViewDTO.builder()
                .id(area.getId())
                .nombre(area.getNombre())
                .tratamientos(
                        area.getTratamientos() != null
                                ? area.getTratamientos().stream()
                                .map(TratamientoViewDTO::fromEntity)
                                .collect(Collectors.toList())
                                : new ArrayList<>()
                )
                .build();
    }
}
