
package com.classicbusinessmodel.classicbusinessmodel.service.impl;

import com.classicbusinessmodel.classicbusinessmodel.dto.customer.CustomerRequest;
import com.classicbusinessmodel.classicbusinessmodel.entity.Customer;
import com.classicbusinessmodel.classicbusinessmodel.repository.CustomerRepository;
import com.classicbusinessmodel.classicbusinessmodel.service.CustomerService;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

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
    @Override
    public Customer addCustomer(CustomerRequest customerRequest) {

        // Check duplicate customer number
        if (customerRepository.existsById(customerRequest.getCustomerNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Customer number already exists"
            );
        }

        // Create Customer entity
        Customer customer = new Customer();

        customer.setCustomerNumber(customerRequest.getCustomerNumber());
        customer.setCustomerName(customerRequest.getCustomerName());
        customer.setContactLastName(customerRequest.getContactLastName());
        customer.setContactFirstName(customerRequest.getContactFirstName());
        customer.setPhone(customerRequest.getPhone());
        customer.setAddressLine1(customerRequest.getAddressLine1());
        customer.setAddressLine2(customerRequest.getAddressLine2());
        customer.setCity(customerRequest.getCity());
        customer.setState(customerRequest.getState());
        customer.setPostalCode(customerRequest.getPostalCode());
        customer.setCountry(customerRequest.getCountry());
        customer.setSalesRepEmployeeNumber(customerRequest.getSalesRepEmployeeNumber());
        customer.setCreditLimit(customerRequest.getCreditLimit());

        // Save customer
        try {
            return customerRepository.saveAndFlush(customer);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sales representative employee number"
            );
        }
    }
}
