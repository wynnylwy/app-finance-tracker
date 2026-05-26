package com.financeflow.api.services;

import com.financeflow.api.controllers.dto.CategoryRequestDto;
import com.financeflow.api.controllers.dto.CategoryResponseDto;
import com.financeflow.api.exceptions.ResourceNotFoundException;
import com.financeflow.api.models.Category;
import com.financeflow.api.models.User;
import com.financeflow.api.repositories.CategoryRepository;
import com.financeflow.api.repositories.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    UserRepository userRepository;

    public List<CategoryResponseDto> getCategoriesByUserId(UUID userId) {
        if (!userRepository.existsById(userId)) throw new ResourceNotFoundException("User not found");
        return categoryRepository.findByUserId(userId).stream().map(CategoryResponseDto::from).toList();
    }

    public CategoryResponseDto createCategoryByUserId(UUID userId, CategoryRequestDto dto) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Category category = new Category();
        category.setUser(user);
        category.setCategoryName(dto.getCategoryName());
        category.setIconName(dto.getIconName());
        category.setIconColorHex(dto.getIconColorHex());
        return CategoryResponseDto.from(categoryRepository.save(category));
    }

    public CategoryResponseDto updateCategoryByUserId(UUID userId, UUID categoryId, CategoryRequestDto dto) {
        Category currentCategory = categoryRepository.findByIdAndUserId(categoryId, userId);
        if (currentCategory == null) throw new ResourceNotFoundException("Unable to update, category not found");
        currentCategory.setCategoryName(dto.getCategoryName());
        currentCategory.setIconName(dto.getIconName());
        currentCategory.setIconColorHex(dto.getIconColorHex());
        return CategoryResponseDto.from(categoryRepository.save(currentCategory));
    }

    public void deleteCategoryByUserId(UUID userId, UUID categoryId) {
        Category currentCategory = categoryRepository.findByIdAndUserId(categoryId, userId);
        if (currentCategory == null) throw new ResourceNotFoundException("Unable to delete, category not found");
        categoryRepository.deleteByIdAndUserId(categoryId, userId);
    }
}