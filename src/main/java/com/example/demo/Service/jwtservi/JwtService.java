package com.example.demo.Service.jwtservi;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;

import javax.crypto.SecretKey;

public interface JwtService {
    String generateToken(String id);

    SecretKey signWithKey();

    Jws<Claims> extractJwt(String jwt);

    String generateRefreshToken(String id);
}
