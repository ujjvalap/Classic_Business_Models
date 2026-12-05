package com.classicbusinessmodel.classicbusinessmodel.controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.classicbusinessmodel.classicbusinessmodel.dto.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.service.EmployeeService;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;
import com.classicbusinessmodel.classicbusinessmodel.dto.ManagerResponseDTO;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import com.classicbusinessmodel.classicbusinessmodel.dto.EmployeeRequestDTO;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    // API 1: Get all employees with search and pagination
    @GetMapping("/get-all")
    public ResponseEntity<Page<EmployeeResponseDTO>> getAllEmployees(

            @RequestParam(defaultValue = "") String keyword,

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<EmployeeResponseDTO> employees =
                employeeService.getAllEmployees(keyword, pageable);

        return ResponseEntity.ok(employees);
    }


    // API 2: Get employee by employee number
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Integer id) {

        EmployeeResponseDTO employee = employeeService.getEmployeeById(id);

        return ResponseEntity.ok(employee);
    }

    //  Get all managers
    @GetMapping("/managers")
    public ResponseEntity<List<ManagerResponseDTO>> getAllManagers() {

        List<ManagerResponseDTO> managers =
                employeeService.getAllManagers();

        return ResponseEntity.ok(managers);
    }



    // API 5: Add new employee
    @PostMapping("/add")
    public ResponseEntity<EmployeeResponseDTO> addEmployee(
            @Valid @RequestBody EmployeeRequestDTO requestDTO) {

        EmployeeResponseDTO employee =
                employeeService.addEmployee(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }



    // API 6: Update Employee
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Integer id,
            @Valid @RequestBody EmployeeRequestDTO requestDTO) {

        EmployeeResponseDTO employee =
                employeeService.updateEmployee(id, requestDTO);

        return ResponseEntity.ok(employee);
    }

}