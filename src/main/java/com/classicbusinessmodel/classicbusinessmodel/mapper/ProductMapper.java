
package com.classicbusinessmodel.classicbusinessmodel.mapper;

import org.springframework.stereotype.Component;

import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductDetailsDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.Product;
import com.classicbusinessmodel.classicbusinessmodel.entity.ProductLine;

@Component
public class ProductMapper {

    public ProductResponseDTO toDTO(Product product) {

        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setProductCode(product.getProductCode());
        dto.setProductName(product.getProductName());

        if (product.getProductLine() != null) {
            dto.setProductLine(product.getProductLine().getProductLine());
        }

        dto.setBuyPrice(product.getBuyPrice());
        dto.setMsrp(product.getMsrp());

        return dto;
    }


public ProductDetailsDTO toDetailsDTO(Product product) {

    ProductDetailsDTO dto = new ProductDetailsDTO();
    dto.setProductCode(product.getProductCode());
    dto.setProductName(product.getProductName());

    if (product.getProductLine() != null) {
        dto.setProductLine(product.getProductLine().getProductLine());
    }

    dto.setProductScale(product.getProductScale());
    dto.setProductVendor(product.getProductVendor());
    dto.setProductDescription(product.getProductDescription());
    dto.setQuantityInStock(product.getQuantityInStock());
    dto.setBuyPrice(product.getBuyPrice());
    dto.setMsrp(product.getMsrp());

    return dto;
    }




public Product toEntity(ProductRequestDTO dto, ProductLine productLine) {

    Product product = new Product();

    product.setProductCode(dto.getProductCode());
    product.setProductName(dto.getProductName());
    product.setProductLine(productLine);
    product.setProductScale(dto.getProductScale());
    product.setProductVendor(dto.getProductVendor());
    product.setProductDescription(dto.getProductDescription());
    product.setQuantityInStock(dto.getQuantityInStock());
    product.setBuyPrice(dto.getBuyPrice());
    product.setMsrp(dto.getMsrp());

    return product;
}

// API 6: Update existing product details
public void updateProductFromDTO(
        ProductRequestDTO dto,
        Product product,
        ProductLine productLine) {

    product.setProductName(dto.getProductName());
    product.setProductLine(productLine);
    product.setProductScale(dto.getProductScale());
    product.setProductVendor(dto.getProductVendor());
    product.setProductDescription(dto.getProductDescription());
    product.setQuantityInStock(dto.getQuantityInStock());
    product.setBuyPrice(dto.getBuyPrice());
    product.setMsrp(dto.getMsrp());
}


}
