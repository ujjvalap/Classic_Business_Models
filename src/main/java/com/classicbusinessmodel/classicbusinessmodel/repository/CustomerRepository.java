package com.classicbusinessmodel.classicbusinessmodel.repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findByCustomerNameContainingIgnoreCase(String customerName);

    Customer findByCustomerNumber(Integer customerNumber);

    List<Customer> findByCustomerNumberBetween(Integer from, Integer to);


}