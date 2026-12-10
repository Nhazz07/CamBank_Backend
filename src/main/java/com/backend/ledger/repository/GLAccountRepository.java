package com.backend.ledger.repository;

import com.backend.ledger.entity.GlAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GLAccountRepository extends JpaRepository<GlAccount, Long> {
    Optional<GlAccount> findByGlCode(String glCode);
    boolean existsByGlCode(String glCode);
}
