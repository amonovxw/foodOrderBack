package com.example.demo.dto;

import java.util.List;

public record LoginResponseDto(
        String accessToken,
        String refreshToken,
        List<String> roles
) {
}