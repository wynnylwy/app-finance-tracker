package com.financeflow.api.controllers;

import com.financeflow.api.controllers.dto.CategoryRequestDto;
import com.financeflow.api.controllers.dto.CategoryResponseDto;
import com.financeflow.api.services.CategoryService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @GetMapping("/users/{userId}")
    public List<CategoryResponseDto> getCategoriesByUserId(@PathVariable UUID userId) {
        return categoryService.getCategoriesByUserId(userId);
    }

    @PostMapping("/users/{userId}")
    public CategoryResponseDto createCategoryByUserId(@PathVariable UUID userId, @Valid @RequestBody CategoryRequestDto dto) {
        return categoryService.createCategoryByUserId(userId, dto);
    }

    @PutMapping("/users/{userId}/{categoryId}")
    public CategoryResponseDto updateCategoryByUserId(@PathVariable UUID userId, @PathVariable UUID categoryId, @Valid @RequestBody CategoryRequestDto dto) {
        return categoryService.updateCategoryByUserId(userId, categoryId, dto);
    }

    @DeleteMapping("/users/{userId}/{categoryId}")
    public void deleteCategoryByUserId(@PathVariable UUID userId, @PathVariable UUID categoryId) {
        categoryService.deleteCategoryByUserId(userId, categoryId);
    }
}