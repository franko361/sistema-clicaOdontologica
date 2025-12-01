package com.example.clinica.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Archivo {

    @Id
    @SequenceGenerator(
            name = "archivo_sequence",
            sequenceName = "archivo_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "archivo_sequence",
            strategy = GenerationType.SEQUENCE
    )

    private Long id;
    private String nombre;
    private String tipo;
    private String url;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "historial_id", nullable = false)
    @JsonBackReference
    private Historial historial;


}
