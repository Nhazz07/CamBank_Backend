package com.backend.account.repository;

import com.backend.account.entity.AccountBalance;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountBalanceRepository extends JpaRepository<AccountBalance, Long> {
    @Lock (LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT ab FROM AccountBalance  ab WHERE ab.accountId = :accountId")
    Optional<AccountBalance> findByIdForUpdate(@Param("accountId") Long accountId);
}
