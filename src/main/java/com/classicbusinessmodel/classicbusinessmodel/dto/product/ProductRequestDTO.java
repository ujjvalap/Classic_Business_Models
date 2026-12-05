package com.classicbusinessmodel.classicbusinessmodel.dto.product;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data

public class ProductRequestDTO {

    @NotBlank(message = "Product code is required")
    @Size(max = 15, message = "Product code cannot exceed 15 characters")
    private String productCode;

    @NotBlank(message = "Product name is required")
    @Size(max = 70, message = "Product name cannot exceed 70 characters")
    private String productName;

    @NotBlank(message = "Product line is required")
    private String productLine;

    @NotBlank(message = "Product scale is required")
    private String productScale;

    @NotBlank(message = "Product vendor is required")
    private String productVendor;

    @NotBlank(message = "Product description is required")
    private String productDescription;

    @NotNull(message = "Quantity in stock is required")
    @PositiveOrZero(message = "Quantity cannot be negative")
    private Integer quantityInStock;

    @NotNull(message = "Buy price is required")
    @DecimalMin(value = "0.01", message = "Buy price must be greater than zero")
    private BigDecimal buyPrice;

    @NotNull(message = "MSRP is required")
    @DecimalMin(value = "0.01", message = "MSRP must be greater than zero")
    private BigDecimal msrp;
    
}
