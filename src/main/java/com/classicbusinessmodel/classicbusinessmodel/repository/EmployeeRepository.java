package com.classicbusinessmodel.classicbusinessmodel.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // API 1: Search employees by name, job title, or office city with pagination
    Page<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrJobTitleContainingIgnoreCaseOrOffice_CityContainingIgnoreCase(
            String firstName,
            String lastName,
            String jobTitle,
            String officeCity,
            Pageable pageable
    );


    // API 3: Find the employee with the highest employee number
    Employee findTopByOrderByEmployeeNumberDesc();



}
