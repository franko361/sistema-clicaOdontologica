package com.example.clinica.repository;

import com.example.clinica.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    List<Usuario> findByRolId(Long rolId);


    Optional<Usuario> findByUsuario(String usuario);


    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.rol.tipo = :rolTipo")
    long countByRolTipo(@Param("rolTipo") String rolTipo);

}




