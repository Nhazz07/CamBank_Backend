package com.backend.customer.service;

import com.backend.customer.dto.request.CreateCustomerRequest;
import com.backend.customer.dto.response.CustomerResponse;
import com.backend.customer.entity.Customer;

import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CreateCustomerRequest request);
    CustomerResponse updateCustomer(Long customerId, CreateCustomerRequest request);
    CustomerResponse getCustomerById(Long customerId);
    CustomerResponse getCustomerByUserId(Long userId);
    List<CustomerResponse> getAllCustomer();
    String generateUniqueCustomerNumber();
}
