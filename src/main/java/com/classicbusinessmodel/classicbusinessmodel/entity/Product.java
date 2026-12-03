
package com.classicbusinessmodel.classicbusinessmodel.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Data

public class Product {

    @Id
    @Column(name = "productCode", length = 15)
    private String productCode;

    @Column(length = 70, nullable = false)
    private String productName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productLine", referencedColumnName = "productLine")
    private ProductLine productLine;

    @Column(length = 10, nullable = false)
    private String productScale;

    @Column(length = 50, nullable = false)
    private String productVendor;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String productDescription;

    private Integer quantityInStock;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal buyPrice;

    @Column(name = "MSRP", precision = 10, scale = 2, nullable = false)
    private BigDecimal msrp;
}
