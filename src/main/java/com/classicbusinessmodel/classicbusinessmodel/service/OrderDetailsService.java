
package com.classicbusinessmodel.classicbusinessmodel.service;

import com.classicbusinessmodel.classicbusinessmodel.entity.Order;
import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetails;
import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetailsId;

import com.classicbusinessmodel.classicbusinessmodel.dto.order.CreateOrderRequest;
import com.classicbusinessmodel.classicbusinessmodel.dto.order.OrderItemRequest;

import com.classicbusinessmodel.classicbusinessmodel.repository.OrderDetailsRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.ArrayList;
import java.math.BigDecimal;

@Service
public class OrderDetailsService {

    private final OrderDetailsRepository orderDetailsRepository;
    private final OrderService orderService;

    public OrderDetailsService(
            OrderDetailsRepository orderDetailsRepository,
            OrderService orderService) {

        this.orderDetailsRepository = orderDetailsRepository;
        this.orderService = orderService;
    }

    // Get all order details
    public List<OrderDetails> getAllOrderDetails() {

        return orderDetailsRepository.findAll();
    }

    // Get products associated with a particular order
    public List<OrderDetails> getDetailsByOrderNumber(
            Integer orderNumber) {

        orderService.getOrderById(orderNumber);

        return orderDetailsRepository
                .findById_OrderNumberOrderByOrderLineNumberAsc(
                        orderNumber);
    }

    // Calculate total order amount
    public BigDecimal getOrderTotal(Integer orderNumber) {

        return getDetailsByOrderNumber(orderNumber)
                .stream()
                .map(detail -> detail.getPriceEach()
                        .multiply(BigDecimal.valueOf(
                                detail.getQuantityOrdered())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Create order with multiple products
    @Transactional
    public List<OrderDetails> createOrderWithItems(
            CreateOrderRequest request) {

        if (request == null || request.getItems() == null
                || request.getItems().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "At least one product is required"
            );
        }

        // Create Order
        Order order = new Order();

        order.setOrderNumber(request.getOrderNumber());
        order.setCustomerNumber(request.getCustomerNumber());
        order.setOrderDate(request.getOrderDate());
        order.setRequiredDate(request.getRequiredDate());
        order.setShippedDate(request.getShippedDate());
        order.setStatus(request.getStatus());
        order.setComments(request.getComments());

        // Save Order
        orderService.createOrder(order);

        // Create Order Details
        List<OrderDetails> detailsList = new ArrayList<>();

        short lineNumber = 1;

        for (OrderItemRequest item : request.getItems()) {

            OrderDetails details = new OrderDetails();

            details.setId(new OrderDetailsId(
                    request.getOrderNumber(),
                    item.getProductCode()
            ));

            details.setQuantityOrdered(
                    item.getQuantityOrdered());

            details.setPriceEach(
                    item.getPriceEach());

            details.setOrderLineNumber(lineNumber++);

            detailsList.add(details);
        }

        // Save all order details
        return orderDetailsRepository.saveAll(detailsList);
    }

    // Update products of an existing order
    @Transactional
    public List<OrderDetails> updateOrderItems(
            Integer orderNumber,
            List<OrderItemRequest> items) {

        // Check whether order exists
        orderService.getOrderById(orderNumber);

        if (items == null || items.isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "At least one product is required"
            );
        }

        // Get existing order details
        List<OrderDetails> existingDetails =
                orderDetailsRepository
                        .findById_OrderNumberOrderByOrderLineNumberAsc(
                                orderNumber);

        // Find maximum line number
        int nextLineNumber = 0;

        for (OrderDetails detail : existingDetails) {

            if (detail.getOrderLineNumber() > nextLineNumber) {
                nextLineNumber = detail.getOrderLineNumber();
            }
        }

        List<OrderDetails> updatedDetails = new ArrayList<>();

        // Update existing products or add new products
        for (OrderItemRequest item : items) {

            if (item.getProductCode() == null
                    || item.getQuantityOrdered() == null
                    || item.getPriceEach() == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Product details are required"
                );
            }

            OrderDetailsId id = new OrderDetailsId(
                    orderNumber,
                    item.getProductCode()
            );

            OrderDetails detail =
                    orderDetailsRepository.findById(id).orElse(null);

            // If product is new, create a new detail
            if (detail == null) {

                detail = new OrderDetails();

                detail.setId(id);

                nextLineNumber++;

                detail.setOrderLineNumber((short) nextLineNumber);
            }

            // Update quantity and price
            detail.setQuantityOrdered(
                    item.getQuantityOrdered());

            detail.setPriceEach(
                    item.getPriceEach());

            updatedDetails.add(detail);
        }

        // Save updated order details
        return orderDetailsRepository.saveAll(updatedDetails);
    }
}
