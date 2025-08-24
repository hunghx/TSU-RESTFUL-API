package com.example.api.service;

import com.example.api.dto.request.CustomerDto;
import com.example.api.entity.Customer;
import com.example.api.exception.NotFoundException;
import com.example.api.mapper.CustomerMapper;
import com.example.api.repository.CustomerRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements ICustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ModelMapper mapper;

    @Override
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer addCustomer(CustomerDto request) {
        // map từ dto -> entity
        Customer entity = mapper.map(request, Customer.class);
        return  customerRepository.save(entity);
    }

    @Override
    public void deleteCustomer(Long id) throws NotFoundException {
        if (!customerRepository.existsById(id)){
            throw new NotFoundException("Customer with id : " +id+" not found");
        }
        customerRepository.deleteById(id);
    }

    @Override
    public Customer findCustomerById(Long id) throws NotFoundException {
        return customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer with id : " +id + " not found"));
    }

    @Override
    public Customer updateCustomer(Long id, CustomerDto request) throws NotFoundException {
        Customer entity =customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer with id : " +id + " not found"));
        copyNonNullProperties(request,entity);
        return customerRepository.save(entity);
    }
    private void copyNonNullProperties(CustomerDto source, Customer target) {
        if (source.getFirstName() != null) {
            target.setFirstName(source.getFirstName());
        }
        if (source.getLastName() != null) {
            target.setLastName(source.getLastName());
        }
        if (source.getEmail() != null) {
            target.setEmail(source.getEmail());
        }
        if (source.getPhone() != null) {
            target.setPhone(source.getPhone());
        }
        if (source.getBirthDate() != null) {
            target.setBirthDate(source.getBirthDate());
        }
        if (source.getSex() != null) {
            target.setSex(source.getSex());
        }
    }
}

