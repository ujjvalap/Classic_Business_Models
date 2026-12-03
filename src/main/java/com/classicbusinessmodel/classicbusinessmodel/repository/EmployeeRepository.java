package com.classicbusinessmodel.classicbusinessmodel.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
