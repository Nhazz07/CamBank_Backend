package com.backend.customer.mapper;

import com.backend.customer.dto.request.CreateCustomerRequest;
import com.backend.customer.dto.response.CustomerResponse;
import com.backend.customer.entity.Customer;
import com.backend.iam.entity.User;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toEntity(CreateCustomerRequest request, User linkedUser, String generatedCustomerNumber){
        return Customer.builder()
                .user(linkedUser)
                .customerNumber(generatedCustomerNumber)
                .firstName(request.firstName().trim())
                .lastName(request.lastName().trim())
                .dateOfBirth(request.dateOfBirth())
                .email(request.email() != null ? request.email().trim().toLowerCase() : null)
                .phone(request.phone().trim())
                .address(request.address() != null ? request.address().trim().toLowerCase() : null )
                .status("ACTIVE")
                .build();
    }

    public CustomerResponse toResponse(Customer customer){
        return new CustomerResponse(
                customer.getCustomerId(),
                customer.getUser() != null ? customer.getUser().getUserId() : null,
                customer.getCustomerNumber(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getDateOfBirth(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress(),
                customer.getStatus(),
                customer.getCreatedAt(),
                customer.getUpdatedAt()
        );
    }
}
