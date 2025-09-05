package com.joelapps.microservices.customer_microservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.joelapps.microservices.customer_microservice.dto.CustomerRequest;
import com.joelapps.microservices.customer_microservice.dto.CustomerResponse;
import com.joelapps.microservices.customer_microservice.exceptions.CustomerNotFoundException;
import com.joelapps.microservices.customer_microservice.mapper.CustomerMapper;
import com.joelapps.microservices.customer_microservice.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public String saveCustomer(CustomerRequest request) {
        var customer = customerRepository.save(customerMapper.toCustomer(request));
        return customer.getId();
    }

    public CustomerResponse getCustomerById(String customerId) {
        return customerRepository.findById(customerId)
                .map(customerMapper::toCustomerResponse)
                .orElseThrow(() -> new CustomerNotFoundException(
                    String.format("Customer with id %s not found", customerId   )));
    }

    public List<CustomerResponse> getCustomers() {
        var customers = customerRepository.findAll();
        return customers.stream()
                .map(customerMapper::toCustomerResponse)
                .toList();
    }

    public void deleteCustomerById(String customerId) {
        customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException(
            String.format("Customer with id %s not found", customerId)));
        customerRepository.deleteById(customerId);

    }
}
