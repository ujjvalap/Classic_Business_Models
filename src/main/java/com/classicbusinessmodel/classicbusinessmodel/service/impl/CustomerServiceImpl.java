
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
import com.classicbusinessmodel.classicbusinessmodel.dto.customer.details.CustomerDetailsResponse;
import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;
import com.classicbusinessmodel.classicbusinessmodel.entity.Order;
import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetails;
import com.classicbusinessmodel.classicbusinessmodel.entity.Payment;
import com.classicbusinessmodel.classicbusinessmodel.entity.Product;
import com.classicbusinessmodel.classicbusinessmodel.repository.EmployeeRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.OrderRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.OrderDetailsRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.ProductRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.PaymentRepository;
import java.util.ArrayList;
import java.util.Objects;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;
    private final ProductRepository productRepository;
    private final PaymentRepository paymentRepository;

    public CustomerServiceImpl(
            CustomerRepository customerRepository,
            EmployeeRepository employeeRepository,
            OrderRepository orderRepository,
            OrderDetailsRepository orderDetailsRepository,
            ProductRepository productRepository,
            PaymentRepository paymentRepository) {

        this.customerRepository = customerRepository;
        this.employeeRepository = employeeRepository;
        this.orderRepository = orderRepository;
        this.orderDetailsRepository = orderDetailsRepository;
        this.productRepository = productRepository;
        this.paymentRepository = paymentRepository;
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

    @Override
    public CustomerDetailsResponse getCustomerDetails(Integer customerNumber) {

        // 1. Fetch customer
        Customer customer = customerRepository.findByCustomerNumber(customerNumber);

        if (customer == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer not found with number: " + customerNumber
            );
        }

        // 2. Fetch assigned Sales Representative
        CustomerDetailsResponse.SalesRepresentativeInfo salesRep = null;

        if (customer.getSalesRepEmployeeNumber() != null) {

            Employee employee = employeeRepository
                    .findById(customer.getSalesRepEmployeeNumber())
                    .orElse(null);

            if (employee != null) {
                salesRep = new CustomerDetailsResponse.SalesRepresentativeInfo(
                        employee.getEmployeeNumber(),
                        employee.getFirstName(),
                        employee.getLastName(),
                        employee.getEmail(),
                        employee.getJobTitle()
                );
            }
        }

        // 3. Fetch customer orders and purchased products
        List<CustomerDetailsResponse.OrderInfo> orderList = new ArrayList<>();

        List<Order> orders = orderRepository.findByCustomerNumber(customerNumber);

        for (Order order : orders) {

            List<CustomerDetailsResponse.ProductInfo> productList =
                    new ArrayList<>();

            List<OrderDetails> orderDetailsList =
                    orderDetailsRepository
                            .findById_OrderNumberOrderByOrderLineNumberAsc(
                                    order.getOrderNumber()
                            );

            for (OrderDetails detail : orderDetailsList) {

                Product product = productRepository
                        .findById(detail.getId().getProductCode())
                        .orElse(null);

                if (product != null) {
                    productList.add(
                            new CustomerDetailsResponse.ProductInfo(
                                    product.getProductCode(),
                                    product.getProductName(),
                                    detail.getQuantityOrdered(),
                                    detail.getPriceEach(),
                                    detail.getOrderLineNumber()
                            )
                    );
                }
            }

            orderList.add(
                    new CustomerDetailsResponse.OrderInfo(
                            order.getOrderNumber(),
                            order.getOrderDate(),
                            order.getRequiredDate(),
                            order.getShippedDate(),
                            order.getStatus(),
                            order.getComments(),
                            productList
                    )
            );
        }

        // 4. Fetch customer payment history
        List<CustomerDetailsResponse.PaymentInfo> paymentList =
                new ArrayList<>();

        List<Payment> payments =
                paymentRepository
                        .findById_CustomerNumberOrderByPaymentDateDesc(
                                customerNumber
                        );

        for (Payment payment : payments) {
            paymentList.add(
                    new CustomerDetailsResponse.PaymentInfo(
                            payment.getId().getCheckNumber(),
                            payment.getPaymentDate(),
                            payment.getAmount()
                    )
            );
        }

        // 5. Prepare customer information
        CustomerDetailsResponse.CustomerInfo customerInfo =
                new CustomerDetailsResponse.CustomerInfo(
                        customer.getCustomerNumber(),
                        customer.getCustomerName(),
                        customer.getContactFirstName(),
                        customer.getContactLastName(),
                        customer.getPhone(),
                        customer.getAddressLine1(),
                        customer.getAddressLine2(),
                        customer.getCity(),
                        customer.getState(),
                        customer.getPostalCode(),
                        customer.getCountry(),
                        customer.getCreditLimit()
                );

        // 6. Return complete customer details
        return new CustomerDetailsResponse(
                customerInfo,
                salesRep,
                orderList,
                paymentList
        );
    }


}
