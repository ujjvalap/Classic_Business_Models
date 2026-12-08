package com.classicbusinessmodel.classicbusinessmodel.repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    List<Order> findByCustomerNumber(Integer customerNumber);

    List<Order> findByStatusIgnoreCase(String status);

    Page<Order> findByCustomerNumber(
            Integer customerNumber, Pageable pageable);

    Page<Order> findByStatusIgnoreCase(
            String status, Pageable pageable);
}