package com.example.clinica.DTO;

import com.example.clinica.entity.Area;
import com.example.clinica.entity.Paciente;
import com.example.clinica.entity.Tratamiento;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TratamientoInputDTO {

    private Long id;
    private String nombre;
    private BigDecimal precio;
    private Long areaId;

    public static TratamientoInputDTO fromEntity(Tratamiento tratamiento) {
        return TratamientoInputDTO.builder()
                .id(tratamiento.getId())
                .nombre(tratamiento.getNombre())
                .precio(tratamiento.getPrecio())
                .areaId(tratamiento.getArea() != null ? tratamiento.getArea().getId() : null)
                .build();
    }

    public Tratamiento toEntity(Area area) {
        return Tratamiento.builder()
                .id(this.id)
                .nombre(this.nombre)
                .precio(this.precio)
                .area(area)
                .build();
    }
}
