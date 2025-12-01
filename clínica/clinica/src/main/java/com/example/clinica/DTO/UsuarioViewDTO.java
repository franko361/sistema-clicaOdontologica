package com.example.clinica.DTO;

import com.example.clinica.entity.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioViewDTO {

    private Long id;
    private String nombres;
    private String apellidos;
    private String usuario;
    private String telefono;
    private String rolNombre;
    private Long rolId;

    public static UsuarioViewDTO fromEntity(Usuario usuario) {
        return UsuarioViewDTO.builder()
                .id(usuario.getId())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .usuario(usuario.getUsuario())
                .telefono(usuario.getTelefono())
                .rolNombre(usuario.getRol() != null ? usuario.getRol().getTipo() : null)
                .rolId(usuario.getRol() != null ? usuario.getRol().getId() : null)
                .build();
    }
}
