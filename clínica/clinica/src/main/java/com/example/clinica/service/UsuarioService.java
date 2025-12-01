package com.example.clinica.service;

import com.example.clinica.DTO.UsuarioInputDTO;
import com.example.clinica.DTO.UsuarioViewDTO;
import com.example.clinica.entity.Rol;
import com.example.clinica.entity.Usuario;
import com.example.clinica.repository.RolRepository;
import com.example.clinica.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    public List<UsuarioViewDTO> getAll() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioViewDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public Optional<Usuario> getById(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> findByUsuario(String usuario) {
        return usuarioRepository.findByUsuario(usuario);
    }

    public UsuarioViewDTO saveFromDTO(UsuarioInputDTO dto) {
        Rol rol = rolRepository.findById(dto.getRolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con ID: " + dto.getRolId()));

        Usuario usuario;

        if (dto.getId() != null) {
            // Actualización de usuario existente
            usuario = usuarioRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + dto.getId()));

            usuario.setNombres(dto.getNombres());
            usuario.setApellidos(dto.getApellidos());
            usuario.setUsuario(dto.getUsuario());
            usuario.setTelefono(dto.getTelefono());
            usuario.setRol(rol);

            // actualiza la contraseña si se envió una nueva
            if (dto.getContrasena() != null && !dto.getContrasena().isBlank()) {
                usuario.setContrasena(dto.getContrasena());
            }

        } else {
            // Creación de nuevo usuario (la contraseña sí es obligatoria)
            if (dto.getContrasena() == null || dto.getContrasena().isBlank()) {
                throw new RuntimeException("La contraseña es obligatoria para nuevos usuarios");
            }

            usuario = Usuario.builder()
                    .nombres(dto.getNombres())
                    .apellidos(dto.getApellidos())
                    .usuario(dto.getUsuario())
                    .telefono(dto.getTelefono())
                    .contrasena(dto.getContrasena())
                    .rol(rol)
                    .build();
        }

        return UsuarioViewDTO.fromEntity(usuarioRepository.save(usuario));
    }

    public void delete(Long id) {
        usuarioRepository.deleteById(id);
    }

    public List<UsuarioViewDTO> obtenerPorRolId(Long rolId) {
        return usuarioRepository.findByRolId(rolId)
                .stream()
                .map(UsuarioViewDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsuario(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        String tipoRol = usuario.getRol().getTipo().toUpperCase();
        String rolNormalizado = Normalizer.normalize(tipoRol, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "");

        return new org.springframework.security.core.userdetails.User(
                usuario.getUsuario(),
                usuario.getContrasena(),
                List.of(new SimpleGrantedAuthority("ROLE_" + rolNormalizado))
        );
    }

    }
