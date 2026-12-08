
package com.classicbusinessmodel.classicbusinessmodel.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Getter
@Setter
@Entity
@NoArgsConstructor


@Table(name = "products")

public class Product {

    @Id
    @Column(name = "productCode", length = 15)
    private String productCode;

    @Column(name = "productName", length = 70, nullable = false)
    private String productName;

    // Many Products belong to One ProductLine
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "productLine", referencedColumnName = "productLine")
//    private ProductLine productLine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "productLine",
            referencedColumnName = "productLine",
            columnDefinition = "VARCHAR(50)"
    )
    private ProductLine productLine;

    @Column(name = "productScale", length = 10)
    private String productScale;

    @Column(name = "productVendor", length = 50)
    private String productVendor;

    @Column(name = "productDescription", columnDefinition = "TEXT")
    private String productDescription;

    @Column(name = "quantityInStock")
    private Integer quantityInStock;

    @Column(name = "buyPrice", precision = 10, scale = 2)
    private BigDecimal buyPrice;

    @Column(name = "MSRP")
    private BigDecimal msrp;
    

}
