package com.backend.customer.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateCustomerRequest(
        Long userId,

        @NotBlank(message = "First name is required")
        @Size(max = 100)
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 100)
        String lastName,

        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth,

        @Email(message = "You need to provide a valid email form")
        @Size(max = 255)
        String email,

        @NotBlank(message = "Phone number is required")
        @Size(max = 30)
        String phone,

        @Size(max = 30)
        String address
) {
}
