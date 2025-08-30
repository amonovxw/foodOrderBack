package com.example.demo.Service.imp.user;

import com.example.demo.Service.jwtservi.JwtService;
import com.example.demo.dto.LoginDto;
import com.example.demo.dto.LoginResponseDto;
import com.example.demo.dto.RegisterDto;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.RoleRepo;
import com.example.demo.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class UserServisImpl implements UserService {
    private final RoleRepo roleRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public Optional<User> register(RegisterDto registerDto) {
        if (userRepo.findByEmail(registerDto.email()).isPresent()) {
            throw new RuntimeException("Bu email bilan foydalanuvchi allaqachon mavjud!");
        }
        Optional<Role> role = roleRepo.findByName("ROLE_USER");
        User user = new User();
        user.setEmail(registerDto.email());
        user.setPassword(passwordEncoder.encode(registerDto.password()));
        user.setPhone(registerDto.phone());
        user.setUsername(registerDto.username());
        user.setRoles(List.of(role.get()));
        User saved = userRepo.save(user);
        return Optional.of(saved);
    }


    @Override
    public LoginResponseDto login(LoginDto loginDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.email(), loginDto.password())
        );
        User user = userRepo.findByEmail(loginDto.email())
                .orElseThrow(() -> new RuntimeException("Foydalanuvchi topilmadi: " + loginDto.email()));
        UUID id = user.getUuid();
        String accessToken = jwtService.generateToken(id.toString());
        String refreshToken = jwtService.generateRefreshToken(id.toString());
        List<String> roles = user.getRoles().stream()
                .map(Role::getName)
                .toList();
        return new LoginResponseDto(accessToken, refreshToken, roles);
    }

    @Override
    public Optional<User> findUserById(UUID id) {
        Optional<User> byId = userRepo.findById(id);
        return byId;
    }

}
