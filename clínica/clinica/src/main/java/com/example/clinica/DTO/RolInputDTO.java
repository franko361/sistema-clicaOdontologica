package com.example.clinica.DTO;

import com.example.clinica.entity.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RolInputDTO {
    private Long id;
    private String tipo;

    public Rol toEntity() {
        return Rol.builder()
                .id(this.id)
                .tipo(this.tipo)
                .build();
    }

    public static RolInputDTO fromEntity(Rol rol) {
        return RolInputDTO.builder()
                .id(rol.getId())
                .tipo(rol.getTipo())
                .build();
    }

}
