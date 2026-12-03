package com.classicbusinessmodel.classicbusinessmodel.controller;

import com.classicbusinessmodel.classicbusinessmodel.entity.Order;
import com.classicbusinessmodel.classicbusinessmodel.service.OrderService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Get all orders
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Get order by order number
    @GetMapping("/{orderNumber}")
    public Order getOrderById(
            @PathVariable Integer orderNumber) {

        return orderService.getOrderById(orderNumber);
    }

    // Get orders by customer number
    @GetMapping("/customer/{customerNumber}")
    public List<Order> getOrdersByCustomerNumber(
            @PathVariable Integer customerNumber) {

        return orderService.getOrdersByCustomerNumber(
                customerNumber);
    }

    // Get orders by status
    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(
            @PathVariable String status) {

        return orderService.getOrdersByStatus(status);
    }
}