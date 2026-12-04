package com.classicbusinessmodel.classicbusinessmodel.controller;

import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetails;
import com.classicbusinessmodel.classicbusinessmodel.service.OrderDetailsService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/orders")
public class OrderDetailsController {

    private final OrderDetailsService orderDetailsService;

    public OrderDetailsController(
            OrderDetailsService orderDetailsService) {

        this.orderDetailsService = orderDetailsService;
    }

    // Get all order details
    @GetMapping("/details")
    public List<OrderDetails> getAllOrderDetails() {
        return orderDetailsService.getAllOrderDetails();
    }

    // Get details of a particular order
    @GetMapping("/{orderNumber}/details")
    public List<OrderDetails> getDetailsByOrderNumber(
            @PathVariable Integer orderNumber) {

        return orderDetailsService
                .getDetailsByOrderNumber(orderNumber);
    }

    // Get total amount of a particular order
    @GetMapping("/{orderNumber}/total")
    public BigDecimal getOrderTotal(
            @PathVariable Integer orderNumber) {

        return orderDetailsService.getOrderTotal(orderNumber);
    }
}