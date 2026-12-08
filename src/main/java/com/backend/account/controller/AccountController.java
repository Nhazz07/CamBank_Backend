package com.backend.account.controller;

import com.backend.account.dto.request.OpenAccountRequest;
import com.backend.account.dto.request.UpdateAccountRequest;
import com.backend.account.dto.response.AccountResponse;
import com.backend.account.service.AccountService;
import com.backend.common.response.ApiResponse;
import com.backend.iam.security.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;
    private final ApplicationContext applicationContext;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<AccountResponse>> openAccount(@Valid @RequestBody OpenAccountRequest request) {
        AccountResponse accountResponse = accountService.openAccount(request);

        ApiResponse<AccountResponse> response = new ApiResponse<>(
                true,
                "Account opened successfully",
                accountResponse
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{accountId}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<AccountResponse>> updateStatus(
            @PathVariable Long accountId,
            @Valid @RequestBody UpdateAccountRequest request
            ){
        AccountResponse accountResponse = accountService.updateAccountStatus(accountId,request);
        ApiResponse<AccountResponse> response = new ApiResponse<>(
                true,
                "Account status updated successfully",
                accountResponse
        );
        return ResponseEntity.ok(response);
    }
    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<List<AccountResponse>>> getMyAccounts(@AuthenticationPrincipal CustomUserDetails principal){
        List<AccountResponse> accountResponse = accountService.getMyAccounts(principal.getUserId());
        ApiResponse<List<AccountResponse>> responses = new ApiResponse<>(
                true,
                "Account retrieved successfully",
                accountResponse
        );
        return ResponseEntity.ok(responses);
    }
    @GetMapping("/number/{accountNumber}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<AccountResponse>> getByAccountNumber(@PathVariable String accountNumber){
        AccountResponse accountResponse = accountService.getAccountNumber(accountNumber);

        ApiResponse<AccountResponse> response = new ApiResponse<>(
                true,
                "Account retrieved successfully",
                accountResponse
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/customer/{customerId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<List<AccountResponse>>> getCustomerId(@PathVariable Long customerId){
        List<AccountResponse> accountResponses = accountService.getAccountsByCustomers(customerId);

        ApiResponse<List<AccountResponse>> response = new ApiResponse<>(
                true,
                "Customer account retrieved successfully",
                accountResponses
        );
        return ResponseEntity.ok(response);
    }
}
