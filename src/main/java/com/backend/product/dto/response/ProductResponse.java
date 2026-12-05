package com.backend.product.dto.response;

import com.backend.product.enums.ProductType;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponse(
        Long productId,
        String productCode,
        String productName,
        ProductType productType,
        String currencyCode,
        BigDecimal minimumOpeningDeposit,
        BigDecimal interestRate,
        String status,
        Instant createdAt,
        Instant updatedAt
) {
}
