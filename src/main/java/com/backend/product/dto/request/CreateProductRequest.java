package com.backend.product.dto.request;

import com.backend.product.enums.ProductType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateProductRequest(

        @NotBlank(message = "Product code is required")
        @Size(max = 30)
        String productCode,

        @NotBlank(message = "Product name is required")
        @Size(max = 180)
        String productName,

        @NotNull(message = "Product type is required")
        ProductType productType,

        @NotBlank(message = "Currency code is required")
        @Size(min = 3, max = 3, message = "Currency code must be 3 characters(e.g. USD, KHR)")
        String currencyCode,

        @NotNull(message = "Minimum opening deposit is required")
        @DecimalMin(value = "0.0000", message = "Minimum opening deposit cannot be negative")
        BigDecimal minimumOpeningDeposit,

        @NotNull(message = "Interest rate is required")
        @DecimalMin(value = "0.000000", message = "Interest rate cannot be negative")
        BigDecimal interestRate
) {
}
