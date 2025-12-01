package com.example.clinica.repository;

import com.example.clinica.entity.Archivo;
import org.springframework.data.jpa.repository.JpaRepository;



public interface ArchivoRepository extends JpaRepository <Archivo, Long> {
}
