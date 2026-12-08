
package com.classicbusinessmodel.classicbusinessmodel.service.impl;

import com.classicbusinessmodel.classicbusinessmodel.dto.customer.CustomerRequest;
import com.classicbusinessmodel.classicbusinessmodel.dto.customer.CustomerUpdateRequest;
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

    // Screen 1: Get all customers
    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Screen 1: Search customer by name
    @Override
    public List<Customer> searchByCustomerName(String customerName) {
        return customerRepository.findByCustomerNameContainingIgnoreCase(customerName);
    }

    // Screen 1: Search customer by number
    @Override
    public Customer searchByCustomerNumber(Integer customerNumber) {
        return customerRepository.findByCustomerNumber(customerNumber);
    }

    // Screen 1: Get total customer count
    @Override
    public long getTotalCustomerCount() {
        return customerRepository.count();
    }

    // Screen 1: Filter customers by number range
    @Override
    public List<Customer> filterByCustomerNumberRange(Integer from, Integer to) {
        return customerRepository.findByCustomerNumberBetween(from, to);
    }

    // Screen 2: Add new customer
    @Override
    public Customer addCustomer(CustomerRequest customerRequest) {

        if (customerRepository.existsById(customerRequest.getCustomerNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Customer number already exists"
            );
        }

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

        try {
            return customerRepository.saveAndFlush(customer);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sales representative employee number"
            );
        }
    }

    // Screen 3: Update existing customer
    @Override
    public Customer updateCustomer(
            Integer customerNumber,
            CustomerUpdateRequest customerUpdateRequest) {

        Customer customer = customerRepository.findByCustomerNumber(customerNumber);

        if (customer == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer not found with number: " + customerNumber
            );
        }

        customer.setCustomerName(customerUpdateRequest.getCustomerName());
        customer.setContactLastName(customerUpdateRequest.getContactLastName());
        customer.setContactFirstName(customerUpdateRequest.getContactFirstName());
        customer.setPhone(customerUpdateRequest.getPhone());
        customer.setAddressLine1(customerUpdateRequest.getAddressLine1());
        customer.setAddressLine2(customerUpdateRequest.getAddressLine2());
        customer.setCity(customerUpdateRequest.getCity());
        customer.setState(customerUpdateRequest.getState());
        customer.setPostalCode(customerUpdateRequest.getPostalCode());
        customer.setCountry(customerUpdateRequest.getCountry());
        customer.setSalesRepEmployeeNumber(
                customerUpdateRequest.getSalesRepEmployeeNumber()
        );
        customer.setCreditLimit(customerUpdateRequest.getCreditLimit());

        try {
            return customerRepository.saveAndFlush(customer);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sales representative employee number or customer data"
            );
        }
    }
}
