package com.example.clinica.controller;

import com.example.clinica.DTO.LoginDTO;
import com.example.clinica.DTO.UsuarioViewDTO;
import com.example.clinica.entity.Usuario;
import com.example.clinica.security.JwtUtil;
import com.example.clinica.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.Normalizer;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/usuarios")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsuario(), request.getContrasena())
        );

        Usuario usuario = usuarioService.findByUsuario(request.getUsuario())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + request.getUsuario()));

        // Normalizar el rol
        String tipoRol = usuario.getRol().getTipo().toUpperCase(); // Ej: ODONTÓLOGO
        String rolNormalizado = Normalizer.normalize(tipoRol, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", ""); // Resultado: ODONTOLOGO

        // Usar el rol limpio en el token
        String token = jwtUtil.generarToken((UserDetails) auth.getPrincipal(), rolNormalizado);

        return ResponseEntity.ok(Map.of(
                "token", token,
                "usuario",UsuarioViewDTO.fromEntity(usuario)
        ));
    }


}
