package com.example.demo.Service.imp.category;

import com.example.demo.dto.CategoryDto;
import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;

    @Override
    public List<Category> allCategory() {
        return categoryRepo.findAll();
    }

    @Override
    public Category createCategory(CategoryDto categoryDto) {
        Category category = new Category();
        category.setName(categoryDto.name());
        return categoryRepo.save(category);
    }

    @Override
    public void deleteCategory(UUID id) {
        categoryRepo.deleteById(id);
    }

    @Override
    public Category updateCategory(UUID id, CategoryDto categoryDto) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found!"));
        category.setName(categoryDto.name());
        return categoryRepo.save(category);
    }

}