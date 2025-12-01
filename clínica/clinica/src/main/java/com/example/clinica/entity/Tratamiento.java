package com.example.clinica.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Tratamiento {

    @Id
    @SequenceGenerator(
            name = "tratamiento_sequence",
            sequenceName = "tratamiento_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "tratamiento_sequence",
            strategy = GenerationType.SEQUENCE
    )
    private Long id;

    private String nombre;
    private BigDecimal precio;

    @OneToMany(mappedBy = "tratamiento")
    @JsonIgnore
    private List<Cita> citas;

    @ManyToOne
    @JoinColumn(name = "area_id")
    @JsonBackReference // ← bien conectado con Area
    private Area area;
}
