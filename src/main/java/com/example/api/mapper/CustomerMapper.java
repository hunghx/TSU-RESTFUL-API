package com.example.api.mapper;

import com.example.api.dto.request.CustomerDto;
import com.example.api.entity.Customer;

public class CustomerMapper {
    public static Customer customerDtoToCustomer(CustomerDto request) {
        Customer entity = new Customer();
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setBirthDate(request.getBirthDate());
        entity.setSex(request.getSex());
        return entity;
    }
}
