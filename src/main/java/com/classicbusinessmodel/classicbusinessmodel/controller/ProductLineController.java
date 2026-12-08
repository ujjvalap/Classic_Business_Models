
package com.classicbusinessmodel.classicbusinessmodel.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.classicbusinessmodel.classicbusinessmodel.dto.productlines.ProductLineDTO;
import com.classicbusinessmodel.classicbusinessmodel.service.ProductLineService;

@RestController
@RequestMapping("/api/v1/product-lines")
public class ProductLineController {

    private final ProductLineService productLineService;

    public ProductLineController(ProductLineService productLineService) {
        this.productLineService = productLineService;
    }
        

    // Get all product categories
    @GetMapping
    public ResponseEntity<List<ProductLineDTO>> getAllProductLines() {
        List<ProductLineDTO> productLines = productLineService.getAllProductLines();
        return ResponseEntity.ok(productLines);
    }
}






