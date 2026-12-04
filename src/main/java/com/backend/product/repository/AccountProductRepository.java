package com.backend.product.repository;

import com.backend.product.entity.AccountProduct;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountProductRepository extends JpaRepository<AccountProduct, Long> {
    Optional<AccountProduct> findByProductCode(String productCode);
    boolean existsByProductCode(String productCode);
    List<AccountProduct> findByStatus(String status);
}
