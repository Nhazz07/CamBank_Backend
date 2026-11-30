package com.backend.organization.dto.response;

import java.time.Instant;
import java.util.List;

public record EmployeeResponse(
        Long employeeId,
        Long userId,
        String email,
        String employeeNumber,
        String firstName,
        String lastName,
        String jobTitle,
        String phone,
        String employeeStatus,
        Instant hiredAt,
        List<BranchAssignmentResponse> branchAssignmentResponses,
        Instant createdAt,
        Instant updatedAt
) {
}
