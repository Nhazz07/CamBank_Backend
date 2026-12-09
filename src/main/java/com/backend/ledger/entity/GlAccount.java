package com.backend.ledger.entity;

import com.backend.common.entity.CreatableEntity;
import com.backend.ledger.enums.EntryType;
import com.backend.ledger.enums.GlAccountType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Entity
@Table(name = "gl_accounts")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class GlAccount extends CreatableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "gl_account_id")
    private Long glAccountId;

    @Column(name = "gl_code", length = 20, nullable = false, unique = true)
    private String glCode;

    @Column(name = "gl_name", length = 100, nullable = false)
    private String glName;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", length = 20, nullable = false)
    private GlAccountType accountType;

    @Enumerated(EnumType.STRING)
    @Column(name = "normal_balance", length = 10, nullable = false)
    private EntryType normalBalance;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GlAccount that)) return false;
        return glAccountId != null && Objects.equals(glAccountId, that.glAccountId);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}