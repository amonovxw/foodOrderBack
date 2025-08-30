package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity(name = "carts")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "title")
    private String title;
    @Column(name = "description")
    private String description;
    @Column(name = "price")
    private Double price;
    @Column(name = "quantity")
    private int quantity;
    @Column(name = "img_path",columnDefinition = "TEXT")
    private String image;
    @Column(name = "is_active")
    private boolean isActive=false;
    @Column(name = "phone")
    private String phone;
    @Column(name = "telegram_username")
    private String username;

}
