package com.foodstore.service.impl;

import com.foodstore.dto.AuthResponseDto;
import com.foodstore.dto.LoginRequestDto;
import com.foodstore.dto.Mapper;
import com.foodstore.dto.UsuarioCreateDto;
import com.foodstore.enums.Rol;
import com.foodstore.exception.BadRequestException;
import com.foodstore.model.Usuario;
import com.foodstore.repository.UsuarioRepository;
import com.foodstore.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public AuthResponseDto login(LoginRequestDto dto) {
        Usuario usuario = usuarioRepository.findByEmailAndEliminadoFalse(dto.email().trim().toLowerCase())
                .orElseThrow(() -> new BadRequestException("Email o contraseña incorrectos"));

        if (!passwordEncoder.matches(dto.password(), usuario.getPassword())) {
            throw new BadRequestException("Email o contraseña incorrectos");
        }

        return Mapper.toAuthResponseDto(usuario);
    }

    @Override
    public AuthResponseDto register(UsuarioCreateDto dto) {
        if (usuarioRepository.existsByEmail(dto.email())) {
            throw new BadRequestException("Ya existe un usuario con el email: " + dto.email());
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.nombre().trim());
        usuario.setApellido(dto.apellido().trim());
        usuario.setEmail(dto.email().trim().toLowerCase());
        usuario.setCelular(dto.celular());
        usuario.setPassword(passwordEncoder.encode(dto.password()));
        usuario.setRol(Rol.USUARIO);

        Usuario guardado = usuarioRepository.save(usuario);

        return Mapper.toAuthResponseDto(guardado);
    }
}