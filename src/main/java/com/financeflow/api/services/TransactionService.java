package com.financeflow.api.services;

import com.financeflow.api.controllers.dto.TransactionDto;
import com.financeflow.api.models.Category;
import com.financeflow.api.models.Transaction;
import com.financeflow.api.models.User;
import com.financeflow.api.repositories.CategoryRepository;
import com.financeflow.api.repositories.TransactionRepository;
import com.financeflow.api.repositories.UserRepository;

import com.financeflow.api.exceptions.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionService {
    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Transaction> getTransactionsByUserId(UUID userId) {
        log.info("Fetching transactions for user ID: {}", userId);
        return transactionRepository.findByUserId(userId);
    }

    public Transaction createTransaction(TransactionDto transactionDto) {
        log.info("[finance_api] Creating transaction for user ID: {}", transactionDto.getUserId());
        Transaction transaction = fromDto(transactionDto);
        return transactionRepository.save(transaction);
    }

    public Transaction fromDto(TransactionDto dto) {
        log.info("[finance_api] Converting TransactionDto to Transaction entity for user ID: {}", dto.getUserId());
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.error("[finance_api] User not found for ID: {}", dto.getUserId());
                    return new ResourceNotFoundException("User not found");
                });
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> {
                    log.error("[finance_api] Category not found for ID: {}", dto.getCategoryId());
                    return new ResourceNotFoundException("Category not found");
                });

        Transaction transaction = new Transaction();
        transaction.setAmount(dto.getAmount());
        transaction.setType(dto.getType());
        transaction.setNote(dto.getNote());
        transaction.setTransactionDate(dto.getTransactionDate() != null ? dto.getTransactionDate() : LocalDateTime.now());
        transaction.setUser(user);
        transaction.setCategory(category);

        return transaction;
    }
}
