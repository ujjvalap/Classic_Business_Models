
package com.classicbusinessmodel.classicbusinessmodel.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductDetailsDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.mapper.ProductMapper;
import com.classicbusinessmodel.classicbusinessmodel.repository.ProductRepository;
import com.classicbusinessmodel.classicbusinessmodel.entity.Product;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository,ProductMapper productMapper) {

        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public Page<ProductResponseDTO> getAllProducts(Pageable pageable) {
        Page<Product> products = productRepository.findAll(pageable);
        return products.map(productMapper::toDTO);
    }

    @Override
    public Page<ProductResponseDTO> searchProducts(String search, Pageable pageable) {
    Page<Product> products =productRepository.findByProductNameContainingIgnoreCase(search, pageable);
    return products.map(productMapper::toDTO);
    }

    // API 3: Get products by selected category
    @Override
    public Page<ProductResponseDTO> getProductsByProductLine(String productLine, Pageable pageable) {
    Page<Product> products =productRepository.findByProductLine_ProductLine(productLine, pageable);
    return products.map(productMapper::toDTO);
}



@Override
public ProductDetailsDTO getProductByCode(String productCode) {

    // Find product using product code
    Product product = productRepository.findById(productCode).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found with code: " + productCode ));

    // Convert Product Entity into ProductDetailsDTO
    return productMapper.toDetailsDTO(product);
}

}
