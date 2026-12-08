package com.classicbusinessmodel.classicbusinessmodel.repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetails;
import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetailsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderDetailsRepository
        extends JpaRepository<OrderDetails, OrderDetailsId> {

    List<OrderDetails> findById_OrderNumberOrderByOrderLineNumberAsc(
            Integer orderNumber);
}