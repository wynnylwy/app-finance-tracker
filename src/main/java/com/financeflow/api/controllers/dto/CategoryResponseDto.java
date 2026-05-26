package com.financeflow.api.controllers.dto;

import com.financeflow.api.models.Category;
import lombok.Data;

import java.util.UUID;

@Data
public class CategoryResponseDto {
    private UUID id;
    private String categoryName;
    private UUID userId;
    private String iconName;
    private String iconColorHex;

    public static CategoryResponseDto from(Category category) {
        CategoryResponseDto dto = new CategoryResponseDto();
        dto.id = category.getId();
        dto.categoryName = category.getCategoryName();
        dto.userId = category.getUser().getId();
        dto.iconName = category.getIconName();
        dto.iconColorHex = category.getIconColorHex();
        return dto;
    }
}