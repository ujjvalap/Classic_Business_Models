
package com.classicbusinessmodel.classicbusinessmodel.service;

import com.classicbusinessmodel.classicbusinessmodel.dto.customer.CustomerRequest;
import com.classicbusinessmodel.classicbusinessmodel.entity.Customer;
import com.classicbusinessmodel.classicbusinessmodel.dto.customer.CustomerUpdateRequest;
import java.util.List;
import com.classicbusinessmodel.classicbusinessmodel.dto.customer.details.CustomerDetailsResponse;

public interface CustomerService {

    List<Customer> getAllCustomers();

    List<Customer> searchByCustomerName(String customerName);

    Customer searchByCustomerNumber(Integer customerNumber);

    long getTotalCustomerCount();

    Customer addCustomer(CustomerRequest customerRequest);
    Customer updateCustomer(Integer customerNumber,
                            CustomerUpdateRequest customerUpdateRequest);

    List<Customer> filterByCustomerNumberRange(Integer from, Integer to);

    CustomerDetailsResponse getCustomerDetails(Integer customerNumber);

}
