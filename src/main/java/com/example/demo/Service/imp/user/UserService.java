package com.example.demo.Service.imp.user;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.LoginResponseDto;
import com.example.demo.dto.RegisterDto;
import com.example.demo.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserService {
    Optional<User> register(RegisterDto registerDto);

    LoginResponseDto login(LoginDto loginDto);

    Optional<User> findUserById(UUID id);
}
