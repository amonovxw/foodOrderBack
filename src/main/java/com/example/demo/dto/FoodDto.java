package com.example.demo.dto;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodDto {
    private UUID id;
    private String name;
    private String description;
    private double price;
    private String categoryName;
    private List<String> imageUrls;
}