package com.backend.customer.repository;

import com.backend.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByCustomerNumber(String customerNumber);
    Optional<Customer> findByUserUserId(Long userId);
    List<Customer> findByPhone(String phone);
    boolean existsByCustomerNumber(String customerNumber);
    boolean existsByUserUserId(Long userId);
}
