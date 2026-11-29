package com.backend.customer.repository;

import com.backend.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByUSerNumber(String customerNumber);
    Optional<Customer> findByUserId(Long userId);
    List<Customer> findByPhone(String phone);
    boolean existsByCustomerNumber(String customerNumber);
    boolean existsByUserUserId(Long userId);
}
