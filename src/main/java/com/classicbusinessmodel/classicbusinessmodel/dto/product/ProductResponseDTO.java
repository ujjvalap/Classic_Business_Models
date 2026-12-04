package com.classicbusinessmodel.classicbusinessmodel.dto.product;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductResponseDTO {

    private String productCode;
    private String productName;
    private String productLine;
    private BigDecimal buyPrice;
    private BigDecimal msrp;
}