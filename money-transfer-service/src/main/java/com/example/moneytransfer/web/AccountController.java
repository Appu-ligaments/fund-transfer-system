package com.example.moneytransfer.web;

import com.example.moneytransfer.domain.Account;
import com.example.moneytransfer.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.DecimalMin;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Validated
@Tag(name = "Accounts", description = "Account management endpoints")
public class AccountController {

    private final AccountService accountService;

    @Operation(summary = "Create an account with initial balance")
    @PostMapping
    public ResponseEntity<Account> create(@RequestParam @DecimalMin("0.00") BigDecimal initialBalance) {
        return ResponseEntity.ok(accountService.createAccount(initialBalance));
    }

    @Operation(summary = "Get account by id")
    @GetMapping("/{id}")
    public ResponseEntity<Account> get(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccount(id));
    }
}
