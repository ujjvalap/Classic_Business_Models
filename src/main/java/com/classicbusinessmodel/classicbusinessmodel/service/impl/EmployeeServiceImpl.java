package com.classicbusinessmodel.classicbusinessmodel.service.impl;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.ManagerResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;
import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import com.classicbusinessmodel.classicbusinessmodel.exception.ResourceNotFoundException;
import com.classicbusinessmodel.classicbusinessmodel.repository.EmployeeRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.OfficeRepository;
import com.classicbusinessmodel.classicbusinessmodel.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final OfficeRepository officeRepository;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            OfficeRepository officeRepository) {

        this.employeeRepository = employeeRepository;
        this.officeRepository = officeRepository;
    }

    // API 1: Get all employees with search and pagination
    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponseDTO> getAllEmployees(
            String keyword,
            Pageable pageable) {

        Page<Employee> employees;

        if (keyword == null || keyword.trim().isEmpty()) {

            employees = employeeRepository.findAll(pageable);

        } else {

            String search = keyword.trim();

            employees = employeeRepository
                    .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrJobTitleContainingIgnoreCaseOrOffice_CityContainingIgnoreCase(
                            search, search, search, search, pageable);
        }

        return employees.map(this::convertToResponseDTO);
    }

    // API 2: Get employee by employee number
    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDTO getEmployeeById(Integer employeeNumber) {

        Employee employee = employeeRepository.findById(employeeNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + employeeNumber
                ));

        return convertToResponseDTO(employee);
    }

    // API 3: Get all managers
    @Override
    @Transactional(readOnly = true)
    public List<ManagerResponseDTO> getAllManagers() {

        List<Employee> employees = employeeRepository.findAll();

        List<Integer> managerIds = new ArrayList<>();

        // Find employee numbers who are managers
        for (Employee employee : employees) {

            if (employee.getManager() != null) {

                Integer managerId =
                        employee.getManager().getEmployeeNumber();

                if (!managerIds.contains(managerId)) {
                    managerIds.add(managerId);
                }
            }
        }

        List<ManagerResponseDTO> managers = new ArrayList<>();

        // Prepare manager response
        for (Employee employee : employees) {

            if (managerIds.contains(employee.getEmployeeNumber())) {

                ManagerResponseDTO dto = new ManagerResponseDTO();

                dto.setEmployeeNumber(employee.getEmployeeNumber());

                dto.setManagerName(
                        employee.getFirstName() + " " +
                                employee.getLastName()
                );

                managers.add(dto);
            }
        }

        return managers;
    }


    // API 4: Add employee
    @Override
    @Transactional
    public EmployeeResponseDTO addEmployee(EmployeeRequestDTO requestDTO) {

        // Clean input values
        String email = requestDTO.getEmail().trim();

        // Check duplicate email
        if (employeeRepository.existsByEmailIgnoreCase(email)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }

        // Generate employee number
        Employee lastEmployee =
                employeeRepository.findTopByOrderByEmployeeNumberDesc();

        Integer nextEmployeeNumber = (lastEmployee == null)
                ? 1001
                : lastEmployee.getEmployeeNumber() + 1;

        Employee employee = new Employee();

        employee.setEmployeeNumber(nextEmployeeNumber);

        // Set employee details
        employee.setFirstName(requestDTO.getFirstName().trim());
        employee.setLastName(requestDTO.getLastName().trim());
        employee.setExtension(requestDTO.getExtension().trim());
        employee.setEmail(email);
        employee.setJobTitle(requestDTO.getJobTitle().trim());

        // Find and set office
        String officeCode = requestDTO.getOfficeCode().trim();

        Office office = officeRepository.findById(officeCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Office not found with code: " + officeCode
                ));

        employee.setOffice(office);

        // Find and set manager
        if (requestDTO.getManagerNumber() != null) {

            if (nextEmployeeNumber.equals(requestDTO.getManagerNumber())) {

                throw new IllegalArgumentException(
                        "Employee cannot be their own manager"
                );
            }

            Employee manager = employeeRepository.findById(
                    requestDTO.getManagerNumber()
            ).orElseThrow(() -> new ResourceNotFoundException(
                    "Manager not found with ID: "
                            + requestDTO.getManagerNumber()
            ));

            employee.setManager(manager);

        } else {

            employee.setManager(null);
        }

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(savedEmployee);
    }

    // API 5: Update employee
    @Override
    @Transactional
    public EmployeeResponseDTO updateEmployee(
            Integer employeeNumber,
            EmployeeRequestDTO requestDTO) {

        // Find existing employee
        Employee employee = employeeRepository.findById(employeeNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + employeeNumber
                ));

        // Clean email
        String email = requestDTO.getEmail().trim();

        // Check duplicate email excluding current employee
        if (employeeRepository.existsByEmailIgnoreCaseAndEmployeeNumberNot(
                email, employeeNumber)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already belongs to another employee"
            );
        }

        // Update employee details
        employee.setFirstName(requestDTO.getFirstName().trim());
        employee.setLastName(requestDTO.getLastName().trim());
        employee.setExtension(requestDTO.getExtension().trim());
        employee.setEmail(email);
        employee.setJobTitle(requestDTO.getJobTitle().trim());

        // Update office
        String officeCode = requestDTO.getOfficeCode().trim();

        Office office = officeRepository.findById(officeCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Office not found with code: " + officeCode
                ));

        employee.setOffice(office);

        // Update manager
        if (requestDTO.getManagerNumber() != null) {

            if (employeeNumber.equals(requestDTO.getManagerNumber())) {

                throw new IllegalArgumentException(
                        "Employee cannot be their own manager"
                );
            }

            Employee manager = employeeRepository.findById(
                    requestDTO.getManagerNumber()
            ).orElseThrow(() -> new ResourceNotFoundException(
                    "Manager not found with ID: "
                            + requestDTO.getManagerNumber()
            ));

            employee.setManager(manager);

        } else {

            employee.setManager(null);
        }

        Employee updatedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(updatedEmployee);
    }

    // Convert Employee Entity into Response DTO
    private EmployeeResponseDTO convertToResponseDTO(Employee employee) {

        EmployeeResponseDTO dto = new EmployeeResponseDTO();

        dto.setEmployeeNumber(employee.getEmployeeNumber());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setExtension(employee.getExtension());
        dto.setEmail(employee.getEmail());
        dto.setJobTitle(employee.getJobTitle());

        dto.setOfficeCity(
                employee.getOffice() != null
                        ? employee.getOffice().getCity()
                        : null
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
