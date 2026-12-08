package com.classicbusinessmodel.classicbusinessmodel.service.impl;
import java.util.List;

import com.classicbusinessmodel.classicbusinessmodel.service.ProductLineService;
import org.springframework.stereotype.Service;
import com.classicbusinessmodel.classicbusinessmodel.dto.productlines.ProductLineDTO;
import com.classicbusinessmodel.classicbusinessmodel.mapper.ProductLineMapper;
import com.classicbusinessmodel.classicbusinessmodel.repository.ProductLineRepository;


@Service
public class ProductLineServiceImpl implements ProductLineService {

    private final ProductLineRepository productLineRepository;
    private final ProductLineMapper productLineMapper;

    public ProductLineServiceImpl(ProductLineRepository productLineRepository,ProductLineMapper productLineMapper) {

        this.productLineRepository = productLineRepository;
        this.productLineMapper = productLineMapper;
    }

    @Override
    public List<ProductLineDTO> getAllProductLines() {

        return productLineRepository.findAll()
        .stream()   
        .map(productLineMapper::toDTO)
        .toList();
    }
}