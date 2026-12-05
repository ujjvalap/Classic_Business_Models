package com.classicbusinessmodel.classicbusinessmodel.service;

import com.classicbusinessmodel.classicbusinessmodel.entity.Order;
import com.classicbusinessmodel.classicbusinessmodel.repository.OrderRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get order by ID
    public Order getOrderById(Integer orderNumber) {
        return orderRepository.findById(orderNumber)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order not found: " + orderNumber));
    }

    // Get orders by customer number
    public List<Order> getOrdersByCustomerNumber(
            Integer customerNumber) {

        return orderRepository.findByCustomerNumber(customerNumber);
    }

    // Get orders by status
    public List<Order> getOrdersByStatus(String status) {

        return orderRepository.findByStatusIgnoreCase(status);
    }

    // Get orders with pagination
    public Page<Order> getPaginatedOrders(int page, int size) {

        Pageable pageable = createPageable(page, size);

        return orderRepository.findAll(pageable);
    }

    // Get customer orders with pagination
    public Page<Order> getPaginatedOrdersByCustomer(
            Integer customerNumber, int page, int size) {

        Pageable pageable = createPageable(page, size);

        return orderRepository.findByCustomerNumber(
                customerNumber, pageable);
    }

    // Get orders by status with pagination
    public Page<Order> getPaginatedOrdersByStatus(
            String status, int page, int size) {

        Pageable pageable = createPageable(page, size);

        return orderRepository.findByStatusIgnoreCase(
                status, pageable);
    }

    // Common pagination configuration
    private Pageable createPageable(int page, int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page must be non-negative and size must be between 1 and 100");
        }

        return PageRequest.of(
                page,
                size,
                Sort.by("orderNumber").ascending()



        );
    }

    // Add new order
    public Order createOrder(Order order) {

        if (order.getOrderNumber() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order Number is required"
            );
        }

        if (orderRepository.existsById(order.getOrderNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Order Number already exists"
            );
        }

        return orderRepository.save(order);
    }
    // Update existing order
    public Order updateOrder(Integer orderNumber, Order updatedOrder) {

        Order existingOrder = getOrderById(orderNumber);

        existingOrder.setOrderDate(updatedOrder.getOrderDate());
        existingOrder.setRequiredDate(updatedOrder.getRequiredDate());
        existingOrder.setShippedDate(updatedOrder.getShippedDate());
        existingOrder.setStatus(updatedOrder.getStatus());
        existingOrder.setComments(updatedOrder.getComments());
        existingOrder.setCustomerNumber(updatedOrder.getCustomerNumber());

        return orderRepository.save(existingOrder);
    }
}

