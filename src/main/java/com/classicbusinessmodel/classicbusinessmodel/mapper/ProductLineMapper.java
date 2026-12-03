
package com.classicbusinessmodel.classicbusinessmodel.mapper;

import java.util.Base64;

import org.springframework.stereotype.Component;

import com.classicbusinessmodel.classicbusinessmodel.dto.productlines.ProductLineDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.ProductLine;

@Component
public class ProductLineMapper {

    // Convert ProductLine Entity to DTO
    public ProductLineDTO toDTO(ProductLine productLine) {

        ProductLineDTO dto = new ProductLineDTO();

        dto.setProductLine(productLine.getProductLine());
        dto.setTextDescription(productLine.getTextDescription());

        if (productLine.getImage() != null) {
            dto.setImage(
                Base64.getEncoder().encodeToString(productLine.getImage())
            );
        }

        return dto;
    }
}
