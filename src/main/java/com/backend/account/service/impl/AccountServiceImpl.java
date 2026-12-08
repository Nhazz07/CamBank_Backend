package com.backend.account.service.impl;


import com.backend.account.dto.request.OpenAccountRequest;
import com.backend.account.dto.request.UpdateAccountRequest;
import com.backend.account.dto.response.AccountResponse;
import com.backend.account.entity.AccountBalance;
import com.backend.account.entity.BankAccount;
import com.backend.account.enums.AccountStatus;
import com.backend.account.mapper.AccountMapper;
import com.backend.account.repository.AccountBalanceRepository;
import com.backend.account.repository.BankAccountRepository;
import com.backend.account.service.AccountService;
import com.backend.common.exception.ResourceNotFoundException;
import com.backend.customer.entity.Customer;
import com.backend.customer.repository.CustomerRepository;
import com.backend.organization.entity.BankBranch;
import com.backend.organization.repository.BankBranchRepository;
import com.backend.product.entity.AccountProduct;
import com.backend.product.repository.AccountProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final BankAccountRepository accountRepository;
    private final AccountBalanceRepository balanceRepository;
    private final CustomerRepository customerRepository;
    private final AccountProductRepository productRepository;
    private final BankBranchRepository branchRepository;
    private final AccountMapper accountMapper;
    @Override
    public AccountResponse openAccount(OpenAccountRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + request.customerId()));
        if (!"ACTIVE".equalsIgnoreCase(customer.getStatus())) {
            throw new IllegalArgumentException("Cannot open account for inactive customer");
        }

        AccountProduct product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Account product not found with id: " + request.productId()));
        if (!"ACTIVE".equalsIgnoreCase(product.getStatus())) {
            throw new IllegalArgumentException("Selected account product is not active");
        }

        BankBranch branch = branchRepository.findById(request.branchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + request.branchId()));
        if (!"ACTIVE".equalsIgnoreCase(branch.getStatus())) {
            throw new IllegalArgumentException("Branch is not active");
        }

        Instant now = Instant.now();
        BankAccount account = BankAccount.builder()
                .accountNumber(generateUniqueAccountNumber())
                .customer(customer)
                .accountProduct(product)
                .branch(branch)
                .currency(product.getCurrency())
                .status(AccountStatus.ACTIVE)
                .openedAt(now)
                .build();

        BankAccount savedAccount = accountRepository.save(account);

        AccountBalance initialBalance = AccountBalance.builder()
                .account(savedAccount)
                .availableBalance(BigDecimal.ZERO)
                .pendingBalance(BigDecimal.ZERO)
                .build();
        AccountBalance savedBalance = balanceRepository.save(initialBalance);

        return accountMapper.toResponse(savedAccount, savedBalance);
    }

    @Override
    public AccountResponse updateAccountStatus(Long accountId, UpdateAccountRequest request) {
        BankAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Bank account not found with id: " + accountId));

        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new IllegalArgumentException("Closed accounts cannot be modified");
        }

        AccountBalance balance = balanceRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account balance not found for account id: " + accountId));

        if (request.status() == AccountStatus.CLOSED) {
            if (balance.getAvailableBalance().compareTo(BigDecimal.ZERO) != 0
                    || balance.getPendingBalance().compareTo(BigDecimal.ZERO) != 0) {
                throw new IllegalArgumentException("Account balance must be zero before closing");
            }
            account.setClosedAt(Instant.now());
        }

        account.setStatus(request.status());
        return accountMapper.toResponse(accountRepository.save(account), balance);
    }

    @Override
    public AccountResponse getAccountNumber(String accountNumber) {
        BankAccount account = accountRepository.findByAccountNumber(accountNumber.trim())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));
        AccountBalance balance = balanceRepository.findById(account.getAccountId()).orElse(null);
        return accountMapper.toResponse(account, balance);
    }

    @Override
    public List<AccountResponse> getAccountsByCustomers(Long customerId) {
        return accountRepository.findByCustomerCustomerId(customerId).stream()
                .map(acc -> accountMapper.toResponse(acc, balanceRepository.findById(acc.getAccountId()).orElse(null)))
                .toList();
    }

    @Override
    public List<AccountResponse> getMyAccounts(Long userId) {
        Customer customer = customerRepository.findByUserUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer profile not found for current user"));
        return getAccountsByCustomers(customer.getCustomerId());
    }

    @Override
    public String generateUniqueAccountNumber() {
        String candidate;
        do {
            long nineDigits = ThreadLocalRandom.current().nextLong(100_000_000L, 1_000_000_000L);
            candidate = "001" + nineDigits;
        } while (accountRepository.existsByAccountNumber(candidate));
        return candidate;
    }

    }

