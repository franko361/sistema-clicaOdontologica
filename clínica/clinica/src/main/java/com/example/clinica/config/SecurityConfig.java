package com.example.clinica.config;

import com.example.clinica.security.JwtRequestFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;


@RequiredArgsConstructor
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtRequestFilter jwtRequestFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Rutas públicas
                        .requestMatchers("/api/usuarios/login", "/api/usuarios/registro").permitAll()
                        .requestMatchers("/api/gsanguineos").permitAll()

                        // Rutas protegidas por rol
                        .requestMatchers("/api/dashboard/resumen").hasRole("ADMINISTRADOR")
                        .requestMatchers("/api/usuarios").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")
                        .requestMatchers("/api/usuarios/odontologos").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")
                        .requestMatchers("/api/areas").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")
                        .requestMatchers("/api/tratamientos", "/api/tratamientos/**").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")
                        .requestMatchers("/api/pacientes", "/api/pacientes/**").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")
                        .requestMatchers("/api/roles").hasRole("ADMINISTRADOR")
                        .requestMatchers("/api/admin/**").hasRole("ADMINISTRADOR")
                        .requestMatchers("/api/asistente/**").hasRole("ASISTENTE")
                        .requestMatchers("/api/odontologo/**").hasRole("ODONTOLOGO")
                        .requestMatchers("/api/citas/mis-citas").hasAnyRole("ODONTOLOGO", "ADMINISTRADOR")
                        .requestMatchers("/api/citas/dto").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")
                        .requestMatchers("/api/citas/**").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")
                        .requestMatchers("/api/historiales/paciente/dto/**").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")
                        .requestMatchers("/api/historiales/**").hasAnyRole("ADMINISTRADOR", "ASISTENTE", "ODONTOLOGO")


                        // Por defecto: cualquier otro endpoint requiere autenticación
                        .anyRequest().authenticated()
                );

        // Filtro JWT antes de UsernamePasswordAuthenticationFilter
        http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return NoOpPasswordEncoder.getInstance();

    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http,
                                                       PasswordEncoder passwordEncoder,
                                                       UserDetailsService userDetailsService) throws Exception {
        AuthenticationManagerBuilder authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder);
        return authBuilder.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:3000")); // Cambia si usas otro frontend
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}



