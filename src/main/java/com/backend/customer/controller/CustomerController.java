package com.backend.customer.controller;

import com.backend.common.response.ApiResponse;
import com.backend.customer.dto.request.CreateCustomerRequest;
import com.backend.customer.dto.response.CustomerResponse;
import com.backend.customer.service.CustomerService;
import com.backend.iam.security.CustomUserDetails;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@Valid @RequestBody CreateCustomerRequest request){
        CustomerResponse customerResponse = customerService.createCustomer(request);

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                "Customer created successfully",
                customerResponse
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(@PathVariable @Positive Long customerId, @Valid @RequestBody CreateCustomerRequest request){
        CustomerResponse customerResponse = customerService.updateCustomer(customerId,request);

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                "Customer updated successfully",
                customerResponse
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{customerId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable @Positive Long customerId){
        CustomerResponse customerResponse = customerService.getCustomerById(customerId);

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                "Customer retrieved successfully",
                customerResponse
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> getMyProfile(@AuthenticationPrincipal CustomUserDetails principal){
        CustomerResponse customerResponse = customerService.getCustomerByUserId(principal.getUserId());

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                "Customer profile retrieved successfully",
                customerResponse
        );
        return ResponseEntity.ok(response);
    }
    @GetMapping("/userId/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerByUserId(@PathVariable @Positive Long userId){
        CustomerResponse customerResponse = customerService.getCustomerByUserId(userId);

        ApiResponse<CustomerResponse> response = new ApiResponse<>(
                true,
                "Customer retrieved successfully",
                customerResponse
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAllCustomer(){
        List<CustomerResponse> customerResponses = customerService.getAllCustomer();

        ApiResponse<List<CustomerResponse>> response = new ApiResponse<>(
                true,
                "All customer retrieved successfully",
                customerResponses
        );
        return ResponseEntity.ok(response);
    }
}
