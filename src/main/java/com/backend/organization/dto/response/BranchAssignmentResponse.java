package com.backend.organization.dto.response;

import java.time.Instant;

public record BranchAssignmentResponse(
        Long assignmentId,
        Long branchId,
        String branchCode,
        String branchName,
        boolean primary,
        Instant assignedFrom,
        Instant assignedUtil
) {
}
