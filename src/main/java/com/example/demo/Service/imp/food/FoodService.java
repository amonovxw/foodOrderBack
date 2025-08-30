package com.example.demo.Service.imp.food;

import com.example.demo.entity.Food;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

public interface FoodService {
    List<Food> getAllFoods();
    Food addFood(String foodJson, List<MultipartFile> files) throws IOException;
    void deleteFood(UUID id);
}