package com.backend.account.dto.response;

import com.backend.account.enums.AccountStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record AccountResponse(
        Long accountId,
        String accountNumber,
        Long customerId,
        String customerName,
        Long productId,
        String productName,
        Long branchId,
        String branchCode,
        String currencyCode,
        AccountStatus status,
        BigDecimal availableBalance,
        BigDecimal pendingBalance,
        Instant openedAt,
        Instant closedAt
) {
}
