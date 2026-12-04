package com.classicbusinessmodel.classicbusinessmodel.service.impl;
import com.classicbusinessmodel.classicbusinessmodel.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.classicbusinessmodel.classicbusinessmodel.service.EmployeeService;
import com.classicbusinessmodel.classicbusinessmodel.repository.EmployeeRepository;
import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;
import com.classicbusinessmodel.classicbusinessmodel.dto.EmployeeResponseDTO;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {

        this.employeeRepository = employeeRepository;
    }

    // API 1: Get all employees with search and pagination
    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponseDTO> getAllEmployees(String keyword, Pageable pageable) {

        Page<Employee>employees;

        if (keyword == null || keyword.trim().isEmpty()) {
            employees = employeeRepository.findAll(pageable);
        } else {
            String search = keyword.trim();

            employees = employeeRepository
                    .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrJobTitleContainingIgnoreCaseOrOffice_CityContainingIgnoreCase(
                            search, search, search, search, pageable);
        }

        return employees.map(employee -> {

            EmployeeResponseDTO dto = new EmployeeResponseDTO();

            dto.setEmployeeNumber(employee.getEmployeeNumber());
            dto.setFirstName(employee.getFirstName());
            dto.setLastName(employee.getLastName());
            dto.setExtension(employee.getExtension());
            dto.setEmail(employee.getEmail());
            dto.setJobTitle(employee.getJobTitle());

            if (employee.getOffice() != null) {
                dto.setOfficeCity(employee.getOffice().getCity());
            }

            if (employee.getManager() != null) {
                dto.setManagerName(
                        employee.getManager().getFirstName() + " " +
                                employee.getManager().getLastName()
                );
            }

            return dto;
        });


    }


    // API 2: Get employee by employee number
    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDTO getEmployeeById(Integer employeeNumber) {

        Employee employee = employeeRepository.findById(employeeNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + employeeNumber
                ));

        EmployeeResponseDTO dto = new EmployeeResponseDTO();

        dto.setEmployeeNumber(employee.getEmployeeNumber());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setExtension(employee.getExtension());
        dto.setEmail(employee.getEmail());
        dto.setJobTitle(employee.getJobTitle());

        dto.setOfficeCity(
                employee.getOffice() != null ? employee.getOffice().getCity() : null
        );

        dto.setManagerName(
                employee.getManager() != null
                        ? employee.getManager().getFirstName() + " " +
                        employee.getManager().getLastName()
                        : null
        );

        return dto;
    }

}