package com.backend.account.dto.request;

import com.backend.account.enums.AccountStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateAccountRequest(
        @NotNull(message = "Account status is required")
        AccountStatus status
) {
}
