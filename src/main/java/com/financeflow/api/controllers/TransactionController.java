package com.financeflow.api.controllers;

import com.financeflow.api.ApiApplication;
import com.financeflow.api.controllers.dto.TransactionDto;
import com.financeflow.api.models.Transaction;
import com.financeflow.api.services.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private static final Logger log = LoggerFactory.getLogger(TransactionController.class);

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/users/{userId}")
    public List<Transaction> getTransactionsByUserId(@PathVariable UUID userId) {
        return transactionService.getTransactionsByUserId(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction addTransaction(@Valid @RequestBody TransactionDto transactionDto) {
        log.info("[finance_api] Creating transaction for user ID: {}", transactionDto.getUserId());
        return transactionService.createTransaction(transactionDto);
    }
}
