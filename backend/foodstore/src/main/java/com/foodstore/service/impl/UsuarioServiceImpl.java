package com.foodstore.service.impl;

import com.foodstore.dto.Mapper;
import com.foodstore.dto.UsuarioCreateDto;
import com.foodstore.dto.UsuarioDto;
import com.foodstore.enums.Rol;
import com.foodstore.exception.BadRequestException;
import com.foodstore.exception.ResourceNotFoundException;
import com.foodstore.model.Usuario;
import com.foodstore.repository.UsuarioRepository;
import com.foodstore.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public UsuarioDto registrar(UsuarioCreateDto dto) {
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

        return Mapper.toUsuarioDto(guardado);
    }

    @Override
    public List<UsuarioDto> listar() {
        return usuarioRepository.findAllByEliminadoFalse()
                .stream()
                .map(Mapper::toUsuarioDto)
                .toList();
    }

    @Override
    public UsuarioDto buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con id " + id + " no encontrado"));

        return Mapper.toUsuarioDto(usuario);
    }

    @Override
    public void eliminar(Long id) {
        Usuario usuario = usuarioRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con id " + id + " no encontrado"));

        usuario.setEliminado(true);
        usuarioRepository.save(usuario);
    }
}