package com.backend.product.dto.response;

public record CurrencyResponse(
        String currencyCode,
        String currencyName,
        String symbol,
        Integer decimalPlaces,
        boolean active
) {
}
