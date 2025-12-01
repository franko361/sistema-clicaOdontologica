package com.example.clinica.DTO;

import com.example.clinica.entity.Rol;
import com.example.clinica.entity.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioInputDTO {

    private Long id; // necesario para edición
    private String nombres;
    private String apellidos;
    private String usuario;
    private String contrasena;
    private String telefono;
    private Long rolId;

    public static UsuarioInputDTO fromEntity(Usuario usuario) {
        return UsuarioInputDTO.builder()
                .id(usuario.getId())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .usuario(usuario.getUsuario())
                .contrasena(usuario.getContrasena())
                .telefono(usuario.getTelefono())
                .rolId(usuario.getRol() != null ? usuario.getRol().getId() : null)
                .build();
    }

    public Usuario toEntity(Rol rol) {
        return Usuario.builder()
                .id(this.id)
                .nombres(this.nombres)
                .apellidos(this.apellidos)
                .usuario(this.usuario)
                .contrasena(this.contrasena)
                .telefono(this.telefono)
                .rol(rol)
                .build();
    }
}
