package com.classicbusinessmodel.classicbusinessmodel.controller;
import com.classicbusinessmodel.classicbusinessmodel.entity.Customer;
import com.classicbusinessmodel.classicbusinessmodel.service.CustomerService;
import org.springframework.web.bind.annotation.*;
import com.classicbusinessmodel.classicbusinessmodel.dto.customer.CustomerRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.classicbusinessmodel.classicbusinessmodel.dto.customer.CustomerUpdateRequest;
import com.classicbusinessmodel.classicbusinessmodel.dto.customer.details.CustomerDetailsResponse;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {

        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/search")
    public List<Customer> searchByCustomerName(
            @RequestParam String customerName) {
        return customerService.searchByCustomerName(customerName);
    }

    @GetMapping("/search/{customerNumber}")
    public Customer searchByCustomerNumber(
            @PathVariable Integer customerNumber) {
        return customerService.searchByCustomerNumber(customerNumber);
    }

    @GetMapping("/count")
    public long getTotalCustomerCount() {
        return customerService.getTotalCustomerCount();
    }

    @GetMapping("/range")
    public List<Customer> filterByCustomerNumberRange(
            @RequestParam Integer from,
            @RequestParam Integer to) {

        return customerService.filterByCustomerNumberRange(from, to);
    }

    @PostMapping
    public ResponseEntity<Customer> addCustomer(
            @Valid @RequestBody CustomerRequest customerRequest) {

        Customer savedCustomer = customerService.addCustomer(customerRequest);

        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    // Screen 3: Update existing customer
    @PutMapping("/{customerNumber}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Integer customerNumber,
            @Valid @RequestBody CustomerUpdateRequest customerUpdateRequest) {

        Customer updatedCustomer = customerService.updateCustomer(
                customerNumber,
                customerUpdateRequest
        );

        return ResponseEntity.ok(updatedCustomer);
    }
    // Screen 4: Get complete customer details
    @GetMapping("/{customerNumber}/details")
    public ResponseEntity<CustomerDetailsResponse> getCustomerDetails(
            @PathVariable Integer customerNumber) {

        CustomerDetailsResponse response =
                customerService.getCustomerDetails(customerNumber);

        return ResponseEntity.ok(response);
    }

}
