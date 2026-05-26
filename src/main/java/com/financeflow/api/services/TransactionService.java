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
        if (!userRepository.existsById(userId)) {
            log.error("[finance_api] User not found for ID: {}", userId);
            throw new ResourceNotFoundException("User not found");
        }
        return transactionRepository.findByUserId(userId);
    }

    public Transaction createTransactionByUserId(UUID userId, TransactionDto transactionDto) {
        Transaction transaction = fromDto(userId, transactionDto);
        return transactionRepository.save(transaction);
    }

    public Transaction updateTransactionByUserId(UUID userId, UUID transactionId, TransactionDto transactionDto) {
        Transaction current = transactionRepository.findByIdAndUserId(transactionId, userId);
        if (current == null) throw new ResourceNotFoundException("Unable to update, transaction not found");

        Category category = categoryRepository.findById(transactionDto.getCategoryId())
                .orElseThrow(() -> {
                    log.error("[finance_api] Category not found for ID: {}", transactionDto.getCategoryId());
                    return new ResourceNotFoundException("Category not found");
                });

        current.setAmount(transactionDto.getAmount());
        current.setType(transactionDto.getType());
        current.setNote(transactionDto.getNote());
        current.setTransactionDate(transactionDto.getTransactionDate() != null ? transactionDto.getTransactionDate() : LocalDateTime.now());
        current.setCategory(category);

        return transactionRepository.save(current);
    }

    public void deleteTransactionByUserId(UUID userId, UUID transactionId) {
        Transaction current = transactionRepository.findByIdAndUserId(transactionId, userId);
        if (current == null) throw new ResourceNotFoundException("Unable to delete, transaction not found");

        transactionRepository.deleteByIdAndUserId(transactionId, userId);
    }

    public Transaction fromDto(UUID userId, TransactionDto transactionDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.error("[finance_api] User not found for ID: {}", userId);
                    return new ResourceNotFoundException("User not found");
                });

        Category category = categoryRepository.findById(transactionDto.getCategoryId())
                .orElseThrow(() -> {
                    log.error("[finance_api] Category not found for ID: {}", transactionDto.getCategoryId());
                    return new ResourceNotFoundException("Category not found");
                });

        Transaction transaction = new Transaction();
        transaction.setUser(user);
        transaction.setAmount(transactionDto.getAmount());
        transaction.setType(transactionDto.getType());
        transaction.setNote(transactionDto.getNote());
        transaction.setTransactionDate(transactionDto.getTransactionDate() != null ? transactionDto.getTransactionDate() : LocalDateTime.now());
        transaction.setCategory(category);

        return transaction;
    }

}
