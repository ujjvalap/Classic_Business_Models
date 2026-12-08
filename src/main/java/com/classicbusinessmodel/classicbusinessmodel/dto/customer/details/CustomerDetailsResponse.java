
package com.classicbusinessmodel.classicbusinessmodel.dto.customer.details;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record CustomerDetailsResponse(
        CustomerInfo customer,
        SalesRepresentativeInfo salesRepresentative,
        List<OrderInfo> orders,
        List<PaymentInfo> payments
) {

    public record CustomerInfo(
            Integer customerNumber,
            String customerName,
            String contactFirstName,
            String contactLastName,
            String phone,
            String addressLine1,
            String addressLine2,
            String city,
            String state,
            String postalCode,
            String country,
            BigDecimal creditLimit
    ) {}

    public record SalesRepresentativeInfo(
            Integer employeeNumber,
            String firstName,
            String lastName,
            String email,
            String jobTitle
    ) {}

    public record OrderInfo(
            Integer orderNumber,
            LocalDate orderDate,
            LocalDate requiredDate,
            LocalDate shippedDate,
            String status,
            String comments,
            List<ProductInfo> products
    ) {}

    public record ProductInfo(
            String productCode,
            String productName,
            Integer quantityOrdered,
            BigDecimal priceEach,
            Short orderLineNumber
    ) {}

    public record PaymentInfo(
            String checkNumber,
            LocalDate paymentDate,
            BigDecimal amount
    ) {}
}
