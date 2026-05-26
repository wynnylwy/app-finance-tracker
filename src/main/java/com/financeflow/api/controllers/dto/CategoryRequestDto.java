package com.financeflow.api.controllers.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CategoryRequestDto {
    @NotNull(message = "Category name is required")
    private String categoryName;
    private String iconName;
    private String iconColorHex;
}