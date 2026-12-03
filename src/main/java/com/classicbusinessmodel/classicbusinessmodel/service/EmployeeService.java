package com.classicbusinessmodel.classicbusinessmodel.service;

import java.util.List;

import com.classicbusinessmodel.classicbusinessmodel.dto.EmployeeResponseDTO;

public interface EmployeeService {

    List<EmployeeResponseDTO> getAllEmployees();
}
