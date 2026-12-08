package com.backend.account.service;

import com.backend.account.dto.request.OpenAccountRequest;
import com.backend.account.dto.request.UpdateAccountRequest;
import com.backend.account.dto.response.AccountResponse;

import java.util.List;

public interface AccountService {

    AccountResponse openAccount(OpenAccountRequest request);
    AccountResponse updateAccountStatus(Long accountId, UpdateAccountRequest request);
    AccountResponse getAccountNumber(String accountNumber);
    List<AccountResponse> getAccountsByCustomers(Long customerId);
    List<AccountResponse> getMyAccounts(Long userId);
    String generateUniqueAccountNumber();
}
