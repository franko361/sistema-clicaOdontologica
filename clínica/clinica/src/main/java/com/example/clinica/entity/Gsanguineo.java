package com.example.clinica.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "grupo_sanguineo")
public class Gsanguineo {

    @Id
    @SequenceGenerator(
            name = "gsanguineo_sequence",
            sequenceName = "gsanguineo_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "gsanguineo_sequence",
            strategy = GenerationType.SEQUENCE
    )
    private Long id;
    private String tipo;

    @OneToMany(mappedBy = "gsanguineo")
    @JsonIgnore // Esto evita bucles al serializar pacientes
    private List<Paciente> pacientes;

}
