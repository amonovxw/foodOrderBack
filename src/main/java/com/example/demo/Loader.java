package com.example.demo;

import com.example.demo.entity.Category;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepo;
import com.example.demo.repository.RoleRepo;
import com.example.demo.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class Loader implements CommandLineRunner {

    private final RoleRepo roleRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final CategoryRepo categoryRepo;

    @Override
    public void run(String... args) throws Exception {
        List<Role> all = roleRepo.findAll();
        if (all.isEmpty()) {
            List<Role> roles = List.of(
                    Role.builder()
                            .name("ROLE_ADMIN")
                            .build(),
                    Role.builder()
                            .name("ROLE_USER")
                            .build()
            );
            roleRepo.saveAll(roles);
        }

        if (userRepo.findAll().isEmpty()) {
            Role roleAdmin = roleRepo.findByName("ROLE_ADMIN").orElseThrow();
            Role roleUser = roleRepo.findByName("ROLE_USER").orElseThrow();

            User admin = User.builder()
                    .email("admin@gmail.com")
                    .password(passwordEncoder.encode("admin123"))
                    .phone("+998500065852")
                    .roles(List.of(roleAdmin))
                    .username("admin")
                    .build();

            User user = User.builder()
                    .email("user@gmail.com")
                    .password(passwordEncoder.encode("user123"))
                    .phone("+998931409997")
                    .roles(List.of(roleUser))
                    .username("user")
                    .build();

            userRepo.saveAll(List.of(admin, user));
        }
        if (categoryRepo.findAll().isEmpty()) {
            Category category1 = Category.builder()
                    .name("Ichimliklar")
                    .build();
            Category category2 = Category.builder()
                    .name("Milliy taomlar")
                    .build();
            Category category3 = Category.builder()
                    .name("Shirinliklar")
                    .build();
            categoryRepo.saveAll(List.of(category1, category2, category3));
        }

    }
}
