package com.backend.customer.service.impl;

import com.backend.common.exception.DuplicateResourceException;
import com.backend.common.exception.ResourceNotFoundException;
import com.backend.customer.dto.request.CreateCustomerRequest;
import com.backend.customer.dto.response.CustomerResponse;
import com.backend.customer.entity.Customer;
import com.backend.customer.mapper.CustomerMapper;
import com.backend.customer.repository.CustomerRepository;
import com.backend.customer.service.CustomerService;
import com.backend.iam.entity.User;
import com.backend.iam.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        User linkedUser = null;
        if(request.userId() != null){
            if(customerRepository.existsByUserUserId(request.userId())){
                throw new DuplicateResourceException("User already linked in a customer profile");
            }

            linkedUser = userRepository.findById(request.userId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + request.userId()));
        }

        String customerNumber = generateUniqueCustomerNumber();
        Customer customer = customerMapper.toEntity(request, linkedUser,customerNumber);
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    public CustomerResponse updateCustomer(Long customerId, CreateCustomerRequest request) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));
        customer.setFirstName(request.firstName().trim());
        customer.setLastName(request.lastName().trim());
        customer.setDateOfBirth(request.dateOfBirth());
        customer.setEmail(request.email() != null ? request.email().trim().toLowerCase() : null);
        customer.setPhone(request.phone().trim());
        customer.setAddress(request.address() != null ? request.address().trim().toLowerCase() : null);

        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    public CustomerResponse getCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + customerId));
        return customerMapper.toResponse(customer);
    }

    @Override
    public CustomerResponse getCustomerByUserId(Long userId) {
        Customer customer = customerRepository.findByUserUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found for user ID:" + userId ));

        return customerMapper.toResponse(customer);
    }

    @Override
    public List<CustomerResponse> getAllCustomer() {
        return customerRepository.findAll().stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    public String generateUniqueCustomerNumber() {
        String candidate;
        do{
            int randomDigits = ThreadLocalRandom.current().nextInt(100000, 100000);
            candidate = "CIF-" + Year.now().getValue() + "-" + randomDigits;
        }while(customerRepository.existsByCustomerNumber(candidate));
        return candidate;
    }
}
