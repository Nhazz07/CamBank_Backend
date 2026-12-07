package com.backend.account.dto.request;

import jakarta.validation.constraints.NotNull;

public record OpenAccountRequest(

        @NotNull(message = "Customer ID is required")
        Long customerId,

        @NotNull(message = "Product ID is required")
        Long productId,

        @NotNull(message = "Branch ID is required")
        Long branchId
) {
}
