package com.example.clinica.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
public class Usuario {

    @Id
    @SequenceGenerator(
            name = "usuario_sequence",
            sequenceName = "usuario_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "usuario_sequence",
            strategy = GenerationType.SEQUENCE
    )
    private Long id;

    private String nombres;
    private String apellidos;
    private String usuario;
    private String contrasena;
    private String telefono;



    @ManyToOne
    @JoinColumn(
            name = "rol_id"
    )
    private Rol rol;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Historial> historiales;

}
