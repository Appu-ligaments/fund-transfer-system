package com.example.moneytransfer.web;

import com.example.moneytransfer.domain.Transaction;
import com.example.moneytransfer.service.TransactionService;
import com.example.moneytransfer.service.dto.TransferRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Transactions", description = "Endpoints for fund transfers and transaction queries")
public class TransactionController {

    private final TransactionService transactionService;

    @Operation(summary = "Transfer funds between accounts")
    @PostMapping("/transactions/transfer")
    public ResponseEntity<Transaction> transfer(@Valid @RequestBody TransferRequest request) {
        Transaction tx = transactionService.transfer(request);
        return ResponseEntity.ok(tx);
    }

    @Operation(summary = "Get transaction by transactionId")
    @GetMapping("/transactions/{transactionId}")
    public ResponseEntity<Transaction> getTransaction(@PathVariable String transactionId) {
        return ResponseEntity.ok(transactionService.getByTransactionId(transactionId));
    }

    @Operation(summary = "Get transactions for an account")
    @GetMapping("/accounts/{accountId}/transactions")
    public ResponseEntity<List<Transaction>> getAccountTransactions(@PathVariable Long accountId) {
        return ResponseEntity.ok(transactionService.getTransactionsForAccount(accountId));
    }
}
