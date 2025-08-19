package com.example.moneytransfer.web;

import com.example.moneytransfer.domain.Transaction;
import com.example.moneytransfer.service.TransactionService;
import com.example.moneytransfer.web.dto.TransactionResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Transaction Queries", description = "Query endpoints for transactions")
public class TransactionQueryController {

    private final TransactionService transactionService;

    @Operation(summary = "Get transaction by transactionId")
    @GetMapping("/transactions/{transactionId}")
    public ResponseEntity<TransactionResponse> getTransaction(@PathVariable String transactionId) {
        Transaction t = transactionService.getByTransactionId(transactionId);
        return ResponseEntity.ok(TransactionResponse.from(t));
    }

    @Operation(summary = "Get transactions for an account")
    @GetMapping("/accounts/{accountId}/transactions")
    public ResponseEntity<List<TransactionResponse>> getAccountTransactions(@PathVariable Long accountId) {
        List<Transaction> txs = transactionService.getTransactionsForAccount(accountId);
        return ResponseEntity.ok(txs.stream().map(TransactionResponse::from).collect(Collectors.toList()));
    }
}
