package com.example.demo.Service.imp.category;

import com.example.demo.dto.CategoryDto;
import com.example.demo.entity.Category;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<Category> allCategory();

    Category createCategory(CategoryDto categoryDto);

    void deleteCategory(UUID id);

    Category updateCategory(UUID id, CategoryDto categoryDto);
}