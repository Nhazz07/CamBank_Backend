package com.backend.organization.dto.request;

import com.backend.iam.enums.RoleCode;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CreateEmployeeRequest(
        @NotBlank(message = "Email isrequired")
        @Email(message = "You need to provide a valid email")
        @Size(max = 255)
        String email,

        @NotBlank(message = "Temporary password is required")
        @Size(min = 8, max = 72, message = "Password must be between 8 and 72 characters")
        String password,

        @NotNull(message = "Role code is required")
        RoleCode roleCode,

        @NotBlank(message = "Employee number is required")
        @Size(max = 30, message = "Employee number must not exceed 30 characters")
        String employeeNumber,

        @NotBlank(message = "First name is rewuired")
        @Size(max = 100)
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 100)
        String lastName,

        @NotBlank(message = "Job title is required")
        String jobTitle,

        @Size(max = 30)
        String phoneNumber,

        @NotNull(message = "primary branch ID is required")
        Long branchId,

        Instant hiredAt
) {
}
