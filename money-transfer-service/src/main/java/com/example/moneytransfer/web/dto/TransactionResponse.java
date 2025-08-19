package com.example.moneytransfer.web.dto;

import com.example.moneytransfer.domain.Transaction;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Value
@Builder
public class TransactionResponse {
    String transactionId;
    Long fromAccountId;
    Long toAccountId;
    BigDecimal amount;
    OffsetDateTime timestamp;
    Transaction.Status status;

    public static TransactionResponse from(Transaction t) {
        return TransactionResponse.builder()
                .transactionId(t.getTransactionId())
                .fromAccountId(t.getFromAccount() != null ? t.getFromAccount().getId() : null)
                .toAccountId(t.getToAccount() != null ? t.getToAccount().getId() : null)
                .amount(t.getAmount())
                .timestamp(t.getTimestamp())
                .status(t.getStatus())
                .build();
    }
}
