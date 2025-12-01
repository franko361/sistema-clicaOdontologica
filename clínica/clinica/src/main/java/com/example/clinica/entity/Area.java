package com.example.clinica.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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
public class Area {

    @Id
    @SequenceGenerator(
            name = "area_sequence",
            sequenceName = "area_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "area_sequence",
            strategy = GenerationType.SEQUENCE
    )
    private Long id;

    private String nombre;

    @OneToMany(
            mappedBy = "area",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER,
            orphanRemoval = true
    )
    @JsonManagedReference // ← bien conectado con Tratamiento
    private List<Tratamiento> tratamientos;

    @OneToMany(mappedBy = "area", cascade = CascadeType.ALL)
    @JsonBackReference // ← suponiendo que Historial apunta a Area
    private List<Historial> historiales;

}
