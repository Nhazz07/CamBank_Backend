package com.backend.organization.dto.request;

import jakarta.validation.constraints.NotNull;

public record AssignBranchRequest(
        @NotNull(message = "Branch ID is required")
        Long branchId,

        boolean primary
) {
}
