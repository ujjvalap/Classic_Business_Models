
package com.classicbusinessmodel.classicbusinessmodel.repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfficeRepository extends JpaRepository<Office, String> {
}
