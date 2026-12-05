
package com.classicbusinessmodel.classicbusinessmodel.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductDetailsDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductResponseDTO;

public interface ProductService {
  
    //Get all products
    Page<ProductResponseDTO> getAllProducts(Pageable pageable);

    //Search products by name
    Page<ProductResponseDTO> searchProducts(String search, Pageable pageable);

    // API 3: Get products by product line/category
    Page<ProductResponseDTO> getProductsByProductLine(String productLine, Pageable pageable);

    // API 4: Get product details by product code
    ProductDetailsDTO getProductByCode(String productCode);

    // API 5: Create new product
    ProductDetailsDTO createProduct(ProductRequestDTO requestDTO);
    
}
