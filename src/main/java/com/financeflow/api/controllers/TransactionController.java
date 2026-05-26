package com.financeflow.api.controllers;

import com.financeflow.api.controllers.dto.TransactionDto;
import com.financeflow.api.models.Transaction;
import com.financeflow.api.services.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @GetMapping("/users/{userId}")
    public List<Transaction> getTransactionsByUserId(@PathVariable UUID userId) {
        return transactionService.getTransactionsByUserId(userId);
    }

    @PostMapping("/users/{userId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction createTransactionByUserId(@PathVariable UUID userId, @Valid @RequestBody TransactionDto transactionDto) {
        return transactionService.createTransactionByUserId(userId, transactionDto);
    }

    @PutMapping("/users/{userId}/{transactionId}")
    public Transaction updateTransactionByUserId(@PathVariable UUID userId, @PathVariable UUID transactionId, @Valid @RequestBody TransactionDto transactionDto) {
        return transactionService.updateTransactionByUserId(userId, transactionId, transactionDto);
    }

    @DeleteMapping("/users/{userId}/{transactionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTransactionByUserId(@PathVariable UUID userId, @PathVariable UUID transactionId) {
        transactionService.deleteTransactionByUserId(userId, transactionId);
    }
}
