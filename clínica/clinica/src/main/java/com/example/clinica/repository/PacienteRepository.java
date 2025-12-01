package com.example.clinica.repository;

import com.example.clinica.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;


public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    List<Paciente> findAllByActivoTrue();


    // Conteo total ya lo hace .count(), pero si tienes un campo "fechaRegistro" sería mejor usarlo aquí
    @Query("SELECT COUNT(p) FROM Paciente p WHERE p.fechaNacimiento >= :fecha")
    long countByFechaNacimientoAfter(@Param("fecha") LocalDate fecha);

}
