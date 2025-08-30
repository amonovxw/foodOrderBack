package com.example.demo.controller;

import com.example.demo.Service.imp.food.FoodService;
import com.example.demo.entity.Food;
import com.example.demo.repository.FoodRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;
    private final FoodRepo foodRepo;

    @GetMapping("/get/{id}")
    public ResponseEntity<Food> getFoodById(@PathVariable UUID id) {
        Optional<Food> food = foodRepo.findById(id);
        return food.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @PostMapping("/add")
    public ResponseEntity<Food> addFood(@RequestParam("food") String foodJson,
                                        @RequestParam("files") List<MultipartFile> files) {
        try {
            Food newFood = foodService.addFood(foodJson, files);
            return new ResponseEntity<>(newFood, HttpStatus.CREATED);
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (RuntimeException e) {
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/get")
    public HttpEntity<?> getAllFoods() {
        List<Food> allFoods = foodService.getAllFoods();
        return new ResponseEntity<>(allFoods, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public HttpEntity<?> deleteFood(@PathVariable UUID id) {
        foodService.deleteFood(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}