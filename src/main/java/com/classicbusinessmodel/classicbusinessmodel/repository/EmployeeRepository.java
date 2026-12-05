package com.classicbusinessmodel.classicbusinessmodel.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // Search employees with pagination
    Page<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrJobTitleContainingIgnoreCaseOrOffice_CityContainingIgnoreCase(
            String firstName,
            String lastName,
            String jobTitle,
            String officeCity,
            Pageable pageable
    );

    // Find highest employee number
    Employee findTopByOrderByEmployeeNumberDesc();

    // Check duplicate email during Add
    boolean existsByEmailIgnoreCase(String email);

    // Check duplicate email during Update
    boolean existsByEmailIgnoreCaseAndEmployeeNumberNot(
            String email,
            Integer employeeNumber
    );
}