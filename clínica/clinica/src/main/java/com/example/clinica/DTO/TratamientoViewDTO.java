package com.example.clinica.DTO;

import com.example.clinica.entity.Tratamiento;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TratamientoViewDTO {

    private Long id;
    private String nombre;
    private BigDecimal precio;
    private String areaNombre;

    public static TratamientoViewDTO fromEntity(Tratamiento tratamiento) {
        return TratamientoViewDTO.builder()
                .id(tratamiento.getId())
                .nombre(tratamiento.getNombre())
                .precio(tratamiento.getPrecio())
                .areaNombre(tratamiento.getArea() != null ? tratamiento.getArea().getNombre() : null)
                .build();
    }
}
