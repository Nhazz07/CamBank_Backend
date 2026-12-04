package com.backend.account.entity;

import com.backend.account.enums.AccountStatus;
import com.backend.common.entity.CreatableEntity;
import com.backend.customer.entity.Customer;
import com.backend.organization.entity.BankBranch;
import com.backend.product.entity.AccountProduct;
import com.backend.product.entity.Currency;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = "bank_accounts")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class BankAccount extends CreatableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private Long accountId;

    @Column(name = "account_number", length = 20, nullable = false, unique = true)
    private String accountNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private AccountProduct accountProduct;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private BankBranch branch;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "currency_code", columnDefinition = "CHAR(3)", nullable = false)
    private Currency currency;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private AccountStatus status = AccountStatus.ACTIVE;
    @Column(name = "opened_at", nullable = false)
    private Instant openedAt;

    @Column(name = "closed_at")
    private Instant closedAt;

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof BankAccount that)) return false;
        return accountId != null && Objects.equals(accountId, that.accountId);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
