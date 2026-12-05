package com.classicbusinessmodel.classicbusinessmodel.controller;

import com.classicbusinessmodel.classicbusinessmodel.entity.Order;
import com.classicbusinessmodel.classicbusinessmodel.service.OrderService;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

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

    // Get order by ID
    @GetMapping("/{orderNumber}")
    public Order getOrderById(
            @PathVariable Integer orderNumber) {

        return orderService.getOrderById(orderNumber);
    }

    // Get orders by customer number
    @GetMapping("/customer/{customerNumber}")
    public List<Order> getOrdersByCustomerNumber(
            @PathVariable Integer customerNumber) {

        return orderService.getOrdersByCustomerNumber(customerNumber);
    }

    // Get orders by status
    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(
            @PathVariable String status) {

        return orderService.getOrdersByStatus(status);
    }

    // Get all orders with pagination
    @GetMapping("/paginated")
    public Page<Order> getPaginatedOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return orderService.getPaginatedOrders(page, size);
    }

    // Get customer orders with pagination
    @GetMapping("/customer/{customerNumber}/paginated")
    public Page<Order> getPaginatedOrdersByCustomer(
            @PathVariable Integer customerNumber,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return orderService.getPaginatedOrdersByCustomer(
                customerNumber, page, size);
    }

    // Get orders by status with pagination
    @GetMapping("/status/{status}/paginated")
    public Page<Order> getPaginatedOrdersByStatus(
            @PathVariable String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return orderService.getPaginatedOrdersByStatus(
                status, page, size);
    }

    // Add new order
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderService.createOrder(order);
    }

    // Update existing order
    @PutMapping("/{orderNumber}")
    public Order updateOrder(
            @PathVariable Integer orderNumber,
            @RequestBody Order order) {

        return orderService.updateOrder(orderNumber, order);
    }
}