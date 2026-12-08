package com.classicbusinessmodel.classicbusinessmodel.service;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.ManagerResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;

public interface EmployeeService {

    // Get All employees
    Page<EmployeeResponseDTO> getAllEmployees(String keyword, Pageable pageable);

    //  Get employee by employee number
    EmployeeResponseDTO getEmployeeById(Integer employeeNumber);

    // Get All Managers
    List<ManagerResponseDTO> getAllManagers();


    // Add employee
    EmployeeResponseDTO addEmployee(EmployeeRequestDTO requestDTO);

    //  Update employee
    EmployeeResponseDTO updateEmployee(
            Integer employeeNumber,
            EmployeeRequestDTO requestDTO
    );

}
