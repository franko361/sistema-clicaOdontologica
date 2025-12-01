package com.example.clinica.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Historial {

    @Id
    @SequenceGenerator(
            name = "historial_sequence",
            sequenceName = "historial_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "historial_sequence",
            strategy = GenerationType.SEQUENCE
    )
    private Long id;
    private LocalDate fecha;
    private String descripcion;
    private String prescripcion;


    @OneToMany(
            mappedBy = "historial",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JsonManagedReference
    private List<Archivo> archivoList;


    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;


    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;


    @ManyToOne
    @JoinColumn(name = "area_id")
    private Area area;

    @ManyToOne
    @JoinColumn(name = "tratamiento_id")
    private Tratamiento tratamiento;
}



