package com.classicbusinessmodel.classicbusinessmodel.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // Get all employees belonging to a specific office
    @EntityGraph(attributePaths = {"office", "manager"})
    List<Employee> findByOffice_OfficeCodeOrderByEmployeeNumberAsc(String officeCode);

    // Get all employees with Office and Manager
    @Override
    @EntityGraph(attributePaths = {"office", "manager"})
    Page<Employee> findAll(Pageable pageable);

    // Search employees with pagination
    @EntityGraph(attributePaths = {"office", "manager"})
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
