package com.example.moneytransfer.service;

import com.example.moneytransfer.domain.Account;
import com.example.moneytransfer.domain.Transaction;
import com.example.moneytransfer.repository.AccountRepository;
import com.example.moneytransfer.repository.TransactionRepository;
import com.example.moneytransfer.service.dto.TransferRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    @Transactional
    public Transaction transfer(TransferRequest request) {
        if (request.getFromAccountId().equals(request.getToAccountId())) {
            throw new IllegalArgumentException("From and To account cannot be the same");
        }
        Account from = accountRepository.findById(request.getFromAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Source account not found: " + request.getFromAccountId()));
        Account to = accountRepository.findById(request.getToAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Destination account not found: " + request.getToAccountId()));

        BigDecimal amount = request.getAmount();
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Transaction tx = Transaction.builder()
                .fromAccount(from)
                .toAccount(to)
                .amount(amount)
                .status(Transaction.Status.FAILED)
                .build();

        if (from.getBalance().compareTo(amount) < 0) {
            log.warn("Insufficient balance in account {} for amount {}", from.getId(), amount);
            tx = transactionRepository.save(tx);
            return tx; // status FAILED
        }

        // Deduct and credit
        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));
        accountRepository.save(from);
        accountRepository.save(to);

        tx.setStatus(Transaction.Status.SUCCESS);
        tx = transactionRepository.save(tx);

        log.info("Transferred {} from {} to {}. TxId={} status={} ", amount, from.getId(), to.getId(), tx.getTransactionId(), tx.getStatus());
        return tx;
    }

    public Transaction getByTransactionId(String transactionId) {
        return transactionRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found: " + transactionId));
    }

    public List<Transaction> getTransactionsForAccount(Long accountId) {
        Account acc = accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found: " + accountId));
        return transactionRepository.findByFromAccountOrToAccountOrderByTimestampDesc(acc, acc);
    }
}
