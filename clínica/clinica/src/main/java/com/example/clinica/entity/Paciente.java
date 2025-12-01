package com.example.clinica.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Paciente {

    @Id
    @SequenceGenerator(
            name = "paciente_sequence",
            sequenceName = "paciente_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "paciente_sequence",
            strategy = GenerationType.SEQUENCE
    )
    private Long id;

    private String nombres;
    private String apellidos;
    private String dni;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String telefono;
    private String correo;
    private String alergias;

    @ManyToOne
    @JoinColumn(
            name = "grupo_sanguineo_id"
    )
    private Gsanguineo gsanguineo;


    @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL)
    @JsonBackReference
    private List<Historial> historiales;

}
