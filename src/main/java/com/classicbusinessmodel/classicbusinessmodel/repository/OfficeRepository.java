
package com.classicbusinessmodel.classicbusinessmodel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Office;

@Repository
public interface OfficeRepository extends JpaRepository<Office, String> {

}
