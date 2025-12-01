package com.example.clinica.repository;

import com.example.clinica.entity.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface CitaRepository extends JpaRepository<Cita, Long> {

    List<Cita> findByUsuarioId(Long usuarioId);

    List<Cita> findByPacienteId(Long pacienteId);

    @Query("SELECT c FROM Cita c " +
            "LEFT JOIN FETCH c.usuario " +
            "LEFT JOIN FETCH c.area " +
            "LEFT JOIN FETCH c.paciente " +
            "LEFT JOIN FETCH c.tratamiento " +
            "WHERE c.id = :id")
    Optional<Cita> findByIdConRelaciones(@Param("id") Long id);


    @Query("SELECT COUNT(c) FROM Cita c WHERE c.fecha = :fecha")
    long countByFecha(@Param("fecha") LocalDate fecha);

    @Query("SELECT COUNT(c) FROM Cita c WHERE c.fecha >= :inicio AND c.fecha < :fin")
    long countByFechaEntre(@Param("inicio") LocalDate inicio, @Param("fin") LocalDate fin);

}
