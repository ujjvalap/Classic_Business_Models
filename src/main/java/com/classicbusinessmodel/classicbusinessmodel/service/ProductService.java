
package com.classicbusinessmodel.classicbusinessmodel.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductDetailsDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductResponseDTO;

public interface ProductService {

    // Get all products
    Page<ProductResponseDTO> getAllProducts(Pageable pageable);

    // Search products by name
    Page<ProductResponseDTO> searchProducts(String search, Pageable pageable);

    // Get products by product line/category
    Page<ProductResponseDTO> getProductsByProductLine(String productLine, Pageable pageable);

    // Search products within selected category
    Page<ProductResponseDTO> searchProductsByProductLine(
            String productLine, String search, Pageable pageable);

    // Get product details by product code
    ProductDetailsDTO getProductByCode(String productCode);

    // Create new product
    ProductDetailsDTO createProduct(ProductRequestDTO requestDTO);

    // Update existing product
    ProductDetailsDTO updateProduct(String productCode, ProductRequestDTO requestDTO);

}
