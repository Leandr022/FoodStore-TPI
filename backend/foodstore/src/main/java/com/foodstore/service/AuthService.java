package com.foodstore.service;

import com.foodstore.dto.AuthResponseDto;
import com.foodstore.dto.LoginRequestDto;
import com.foodstore.dto.UsuarioCreateDto;

public interface AuthService {

    AuthResponseDto login(LoginRequestDto dto);

    AuthResponseDto register(UsuarioCreateDto dto);
}