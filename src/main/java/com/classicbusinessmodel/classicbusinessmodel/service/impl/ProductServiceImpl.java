package com.classicbusinessmodel.classicbusinessmodel.service.impl;

import com.classicbusinessmodel.classicbusinessmodel.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductDetailsDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.mapper.ProductMapper;
import com.classicbusinessmodel.classicbusinessmodel.repository.ProductLineRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.ProductRepository;
import com.classicbusinessmodel.classicbusinessmodel.entity.Product;
import com.classicbusinessmodel.classicbusinessmodel.entity.ProductLine;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final ProductLineRepository productLineRepository;

    public ProductServiceImpl(
        ProductRepository productRepository,
        ProductMapper productMapper,
        ProductLineRepository productLineRepository) {

        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.productLineRepository = productLineRepository;
    }

    @Override
    public Page<ProductResponseDTO> getAllProducts(Pageable pageable) {
        Page<Product> products = productRepository.findAll(pageable);
        return products.map(productMapper::toDTO);
    }

    @Override
    public Page<ProductResponseDTO> searchProducts(String search, Pageable pageable) {
        Page<Product> products =
                productRepository.findByProductNameContainingIgnoreCase(search, pageable);

        return products.map(productMapper::toDTO);
    }

    // API 3: Get products by selected category
    @Override
    public Page<ProductResponseDTO> getProductsByProductLine(
            String productLine, Pageable pageable) {

        Page<Product> products =
                productRepository.findByProductLine_ProductLine(productLine, pageable);

        return products.map(productMapper::toDTO);
    }

    // Search products within selected category
    @Override
    public Page<ProductResponseDTO> searchProductsByProductLine(
            String productLine, String search, Pageable pageable) {

        Page<Product> products =
                productRepository.findByProductLine_ProductLineAndProductNameContainingIgnoreCase( productLine, search, pageable);

        return products.map(productMapper::toDTO);
    }

    @Override
    public ProductDetailsDTO getProductByCode(String productCode) {

        // Find product using product code
        Product product = productRepository.findById(productCode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found with code: " + productCode));

        // Convert Product Entity into ProductDetailsDTO
        return productMapper.toDetailsDTO(product);
    }

    @Override
    public ProductDetailsDTO createProduct(ProductRequestDTO requestDTO) {

        // Check duplicate product code
        if (productRepository.existsById(requestDTO.getProductCode())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Product already exists with code: " + requestDTO.getProductCode()
            );
        }

        // Find existing product category
        ProductLine productLine = productLineRepository
                .findById(requestDTO.getProductLine())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product category not found: " + requestDTO.getProductLine()
                ));

        // Convert DTO into Product Entity
        Product product = productMapper.toEntity(requestDTO, productLine);

        // Save product in database
        Product savedProduct = productRepository.save(product);

        // Return created product details
        return productMapper.toDetailsDTO(savedProduct);
    }

    // API 6: Update existing product
    @Override
    public ProductDetailsDTO updateProduct(
            String productCode, ProductRequestDTO requestDTO) {

        // Find existing product
        Product product = productRepository.findById(productCode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found with code: " + productCode));

        // Find product category
        ProductLine productLine = productLineRepository
                .findById(requestDTO.getProductLine())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product category not found: " + requestDTO.getProductLine()
                ));

        // Update product using mapper
        productMapper.updateProductFromDTO(
                requestDTO,
                product,
                productLine
        );

        // Save updated product
        Product updatedProduct = productRepository.save(product);

        return productMapper.toDetailsDTO(updatedProduct);
    }
}
