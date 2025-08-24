package com.example.api.service;

import com.example.api.dto.request.CustomerDto;
import com.example.api.entity.Customer;
import com.example.api.exception.NotFoundException;

import java.util.List;

public interface ICustomerService {
    List<Customer> getCustomers();
    Customer addCustomer(CustomerDto request);
    void deleteCustomer(Long id) throws NotFoundException;
    Customer findCustomerById(Long id) throws NotFoundException;
    Customer updateCustomer(Long id, CustomerDto request) throws NotFoundException;
}
