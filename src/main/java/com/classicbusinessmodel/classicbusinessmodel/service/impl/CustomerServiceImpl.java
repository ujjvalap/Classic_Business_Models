
package com.classicbusinessmodel.classicbusinessmodel.service.impl;

import com.classicbusinessmodel.classicbusinessmodel.entity.Customer;
import com.classicbusinessmodel.classicbusinessmodel.repository.CustomerRepository;
import com.classicbusinessmodel.classicbusinessmodel.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public List<Customer> searchByCustomerName(String customerName) {
        return customerRepository.findByCustomerNameContainingIgnoreCase(customerName);
    }

    @Override
    public Customer searchByCustomerNumber(Integer customerNumber) {
        return customerRepository.findByCustomerNumber(customerNumber);
    }

    @Override
    public long getTotalCustomerCount() {
        return customerRepository.count();
    }

    @Override
    public List<Customer> filterByCustomerNumberRange(Integer from, Integer to) {
        return customerRepository.findByCustomerNumberBetween(from, to);
    }
}
