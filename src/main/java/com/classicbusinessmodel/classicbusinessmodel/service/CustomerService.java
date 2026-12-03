
package com.classicbusinessmodel.classicbusinessmodel.service;

import com.classicbusinessmodel.classicbusinessmodel.entity.Customer;
import java.util.List;

public interface CustomerService {

    List<Customer> getAllCustomers();

    List<Customer> searchByCustomerName(String customerName);

    Customer searchByCustomerNumber(Integer customerNumber);

    long getTotalCustomerCount();

    List<Customer> filterByCustomerNumberRange(Integer from, Integer to);
}
