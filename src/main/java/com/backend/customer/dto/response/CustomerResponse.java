package com.backend.customer.dto.response;

import java.time.Instant;
import java.time.LocalDate;

public record CustomerResponse(
        Long customerId,
        Long userId,
        String customerNumber,
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        String email,
        String phone,
        String address,
        String status,
        Instant createdAt,
        Instant updatedAt
) {
}
