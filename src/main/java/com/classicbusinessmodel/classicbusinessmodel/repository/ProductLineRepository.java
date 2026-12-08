
package com.classicbusinessmodel.classicbusinessmodel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.ProductLine;

@Repository
public interface ProductLineRepository extends JpaRepository<ProductLine, String> {

}
