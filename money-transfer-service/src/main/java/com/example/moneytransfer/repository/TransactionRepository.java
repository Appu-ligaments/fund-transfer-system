package com.example.moneytransfer.repository;

import com.example.moneytransfer.domain.Account;
import com.example.moneytransfer.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Optional<Transaction> findByTransactionId(String transactionId);

    List<Transaction> findByFromAccountOrToAccountOrderByTimestampDesc(Account from, Account to);
}
