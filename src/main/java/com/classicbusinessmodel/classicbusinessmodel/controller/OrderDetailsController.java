package com.classicbusinessmodel.classicbusinessmodel.controller;

import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetails;
import com.classicbusinessmodel.classicbusinessmodel.dto.order.OrderItemRequest;
import com.classicbusinessmodel.classicbusinessmodel.service.OrderDetailsService;
import com.classicbusinessmodel.classicbusinessmodel.dto.order.CreateOrderRequest;
import org.springframework.http.HttpStatus;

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
    // Create order with multiple products
    @PostMapping("/with-items")
    @ResponseStatus(HttpStatus.CREATED)
    public List<OrderDetails> createOrderWithItems(
            @RequestBody CreateOrderRequest request) {

        return orderDetailsService.createOrderWithItems(request);
    }
    // Update products of an existing order
    @PutMapping("/{orderNumber}/items")
    public List<OrderDetails> updateOrderItems(
            @PathVariable Integer orderNumber,
            @RequestBody List<OrderItemRequest> items) {

        return orderDetailsService.updateOrderItems(
                orderNumber, items);
    }
}