package com.financeflow.api.controllers.dto;

import com.financeflow.api.models.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Data;

@Data
public class TransactionDto {
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be a positive value")
    private BigDecimal amount;
    @NotNull(message = "Transaction type is required")
    private TransactionType type;
    @Nullable
    private String note;
    private LocalDateTime transactionDate;
    @NotNull(message = "User ID is required")
    private UUID userId;
    @NotNull(message = "Category ID is required")
    private UUID categoryId;
}
