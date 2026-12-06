
package com.classicbusinessmodel.classicbusinessmodel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {


      // API 2: Search products by product name
       Page<Product> findByProductNameContainingIgnoreCase(String productName, Pageable pageable);

    // API 3: Get products by selected product line/category
       Page<Product> findByProductLine_ProductLine(String productLine, Pageable pageable);
       
       Page<Product> findByProductLine_ProductLineAndProductNameContainingIgnoreCase(
        String productLine, String search, Pageable pageable);

}
