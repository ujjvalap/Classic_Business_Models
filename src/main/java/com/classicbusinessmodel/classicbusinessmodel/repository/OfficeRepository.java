
package com.classicbusinessmodel.classicbusinessmodel.repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.OfficeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfficeRepository extends JpaRepository<OfficeEntity, String> {
}
