package com.financeflow.api.controllers.dto;

import com.financeflow.api.models.User;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class UserResponseDto {
    private UUID id;
    private String email;
    private LocalDateTime createdAt;

    public static UserResponseDto from(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.id = user.getId();
        dto.email = user.getEmail();
        dto.createdAt = user.getCreatedAt();
        return dto;
    }
}