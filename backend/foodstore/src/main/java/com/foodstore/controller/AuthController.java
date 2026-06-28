package com.foodstore.controller;

import com.foodstore.dto.AuthResponseDto;
import com.foodstore.dto.LoginRequestDto;
import com.foodstore.dto.UsuarioCreateDto;
import com.foodstore.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponseDto login(@Valid @RequestBody LoginRequestDto dto) {
        return authService.login(dto);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public AuthResponseDto register(@Valid @RequestBody UsuarioCreateDto dto) {
        return authService.register(dto);
    }
}