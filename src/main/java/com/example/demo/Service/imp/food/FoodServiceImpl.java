package com.example.demo.Service.imp.food;

import com.example.demo.entity.Category;
import com.example.demo.entity.Food;
import com.example.demo.entity.Image;
import com.example.demo.repository.CategoryRepo;
import com.example.demo.repository.FoodRepo;
import com.example.demo.repository.ImageRepo;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

@Service
@RequiredArgsConstructor
public class FoodServiceImpl implements FoodService {

    private final FoodRepo foodRepo;
    private final CategoryRepo categoryRepo;
    private final ImageRepo imageRepo;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<Food> getAllFoods() {
        return foodRepo.findAll();
    }

    @Override
    @Transactional
    public Food addFood(String foodJson, List<MultipartFile> files) throws IOException {
        Food food = objectMapper.readValue(foodJson, Food.class);
        if (food.getCategory() != null && food.getCategory().getId() != null) {
            Category category = categoryRepo.findById(food.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found with ID: " + food.getCategory().getId()));
            food.setCategory(category);
        }
        Food savedFood = foodRepo.save(food);
        List<Image> imageList = new ArrayList<>();
        String uploadDir = "uploads/";
        Path uploadPath = Paths.get(uploadDir);
        Files.createDirectories(uploadPath);
        for (MultipartFile file : files) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            Image image = new Image();
            image.setPath(fileName);
            image.setFood(savedFood);
            imageList.add(image);
        }
        savedFood.setImages(imageList);
        foodRepo.save(savedFood);
        return savedFood;
    }

    @Override
    public void deleteFood(UUID id) {
        foodRepo.deleteById(id);
    }

}