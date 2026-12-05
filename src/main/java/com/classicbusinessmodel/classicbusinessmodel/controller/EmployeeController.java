package com.classicbusinessmodel.classicbusinessmodel.controller;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.ManagerResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.service.EmployeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@Validated
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //  Get all employees with search and pagination
    @GetMapping("/get-all")
    public ResponseEntity<Page<EmployeeResponseDTO>> getAllEmployees(

            @RequestParam(defaultValue = "") String keyword,

            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page number cannot be negative")
            int page,

            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Page size must be at least 1")
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<EmployeeResponseDTO> employees =
                employeeService.getAllEmployees(keyword, pageable);

        return ResponseEntity.ok(employees);
    }

    // Get employee by employee number
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(

            @PathVariable
            @Positive(message = "Employee ID must be positive")
            Integer id) {

        EmployeeResponseDTO employee =
                employeeService.getEmployeeById(id);

        return ResponseEntity.ok(employee);
    }

    // Get all managers
    @GetMapping("/managers")
    public ResponseEntity<List<ManagerResponseDTO>> getAllManagers() {

        List<ManagerResponseDTO> managers =
                employeeService.getAllManagers();

        return ResponseEntity.ok(managers);
    }

    // Add employee
    @PostMapping("/add")
    public ResponseEntity<EmployeeResponseDTO> addEmployee(

            @Valid @RequestBody EmployeeRequestDTO requestDTO) {

        EmployeeResponseDTO employee =
                employeeService.addEmployee(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }

    //  Update employee
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(

            @PathVariable
            @Positive(message = "Employee ID must be positive")
            Integer id,

            @Valid @RequestBody EmployeeRequestDTO requestDTO) {

        EmployeeResponseDTO employee =
                employeeService.updateEmployee(id, requestDTO);

        return ResponseEntity.ok(employee);
    }
}
