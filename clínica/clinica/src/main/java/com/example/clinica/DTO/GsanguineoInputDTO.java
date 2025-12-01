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
public class GsanguineoInputDTO {

    private String tipo;

    public Gsanguineo toEntity() {
        return Gsanguineo.builder()
                .tipo(this.tipo)
                .build();
    }
}
