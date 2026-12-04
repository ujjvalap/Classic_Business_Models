
package com.classicbusinessmodel.classicbusinessmodel.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductResponseDTO;

public interface ProductService {

    Page<ProductResponseDTO> getAllProducts(Pageable pageable);

    Page<ProductResponseDTO> searchProducts(String search, Pageable pageable);
}
