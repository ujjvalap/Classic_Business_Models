package com.classicbusinessmodel.classicbusinessmodel.dto.product;


import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProductDetailsDTO {

    private String productCode;
    private String productName;
    private String productLine;
    private String productScale;
    private String productVendor;
    private String productDescription;
    private Integer quantityInStock;
    private BigDecimal buyPrice;
    private BigDecimal msrp;
    private byte[] image;
}
