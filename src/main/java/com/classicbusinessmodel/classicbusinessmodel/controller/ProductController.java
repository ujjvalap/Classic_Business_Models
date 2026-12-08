
package com.classicbusinessmodel.classicbusinessmodel.controller;
import org.springframework.web.bind.annotation.CrossOrigin; 

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductDetailsDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.service.ProductService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:8081")



@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponseDTO>> getAllProducts(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String search) {
            Pageable pageable = PageRequest.of(page, size);
            Page<ProductResponseDTO> products;

        if (search != null && !search.trim().isEmpty()) {
            products = productService.searchProducts(search.trim(), pageable);
      } 

        else {
                 products = productService.getAllProducts(pageable);
             }

             return ResponseEntity.ok(products);
    }




// API 3: Get products by selected product line/category with search
@GetMapping("/by-line/{productLine}")
public ResponseEntity<Page<ProductResponseDTO>> getProductsByProductLine(

        @PathVariable String productLine,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(required = false) String search) {

    Pageable pageable = PageRequest.of(page, size);

    Page<ProductResponseDTO> products;

    if (search != null && !search.trim().isEmpty()) {

        products = productService.searchProductsByProductLine(
                productLine, search.trim(), pageable);

    } else {

        products = productService.getProductsByProductLine(
                productLine, pageable);
    }

    return ResponseEntity.ok(products);
}

// API 4: Get Product By ID
@GetMapping("/{productCode}")
public ResponseEntity<ProductDetailsDTO> getProductByCode(@PathVariable String productCode) {
ProductDetailsDTO product =productService.getProductByCode(productCode);
return ResponseEntity.ok(product);
}



    // API 5: Create new product
    @PostMapping
    public ResponseEntity<ProductDetailsDTO> createProduct(
    @Valid @RequestBody ProductRequestDTO requestDTO) {

    ProductDetailsDTO createdProduct =productService.createProduct(requestDTO);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);

    }

    // API 6: Update existing product
@PutMapping("/{productCode}")
public ResponseEntity<ProductDetailsDTO> updateProduct(@PathVariable String productCode,
@Valid @RequestBody ProductRequestDTO requestDTO) {ProductDetailsDTO updatedProduct =productService.updateProduct(productCode, requestDTO);
    return ResponseEntity.ok(updatedProduct);
}


}
