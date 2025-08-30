package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Entity(name = "application")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true, length = 150)
    @NotNull
    private String email;
    @Column(name = "phone",unique = true)
    private String phone;
    @Column(name = "description")
    private String description;
}
