package com.classicbusinessmodel.classicbusinessmodel.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.classicbusinessmodel.classicbusinessmodel.dto.EmployeeRequestDTO;



import java.util.List;

import com.classicbusinessmodel.classicbusinessmodel.dto.EmployeeResponseDTO;

public interface EmployeeService {

    Page<EmployeeResponseDTO> getAllEmployees(String keyword, Pageable pageable);
    // API 2: Get employee by employee number
    EmployeeResponseDTO getEmployeeById(Integer employeeNumber);


}
