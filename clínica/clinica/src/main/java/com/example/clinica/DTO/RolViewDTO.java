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
public class RolViewDTO {

    private Long id;
    private String tipo;

    public static RolViewDTO fromEntity(Rol rol) {
        return RolViewDTO.builder()
                .id(rol.getId())
                .tipo(rol.getTipo())
                .build();
    }
}
