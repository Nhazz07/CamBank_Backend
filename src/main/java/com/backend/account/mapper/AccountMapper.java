package com.backend.account.mapper;

import com.backend.account.dto.response.AccountResponse;
import com.backend.account.entity.AccountBalance;
import com.backend.account.entity.BankAccount;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AccountMapper {
    private final ApplicationContext applicationContext;

    public AccountMapper(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    public AccountResponse toResponse(BankAccount account, AccountBalance balance){
    String fullName = account.getCustomer().getFirstName() + " " + account.getCustomer().getLastName();
    BigDecimal available = balance != null ? balance.getAvailableBalance() : BigDecimal.ZERO;
    BigDecimal pending = balance != null ? balance.getPendingBalance() : BigDecimal.ZERO;

    return new AccountResponse(
            account.getAccountId(),
            account.getAccountNumber(),
            account.getCustomer().getCustomerId(),
            fullName,
            account.getAccountProduct().getProductId(),
            account.getAccountProduct().getProductName(),
            account.getBranch().getBranchId(),
            account.getBranch().getBranchCode(),
            account.getCurrency().getCurrencyCode(),
            account.getStatus(),
            available,
            pending,
            account.getOpenedAt(),
            account.getClosedAt()
    );
}
}
