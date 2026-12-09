package com.classicbusinessmodel.classicbusinessmodel.service.impl;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.ManagerResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;
import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import com.classicbusinessmodel.classicbusinessmodel.exception.ResourceNotFoundException;
import com.classicbusinessmodel.classicbusinessmodel.mapper.EmployeeMapper;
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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final OfficeRepository officeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            OfficeRepository officeRepository,
            EmployeeMapper employeeMapper) {

        this.employeeRepository = employeeRepository;
        this.officeRepository = officeRepository;
        this.employeeMapper = employeeMapper;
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

        return employees.map(employeeMapper::toResponseDTO);
    }

    // API 2: Get employee by employee number
    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDTO getEmployeeById(Integer employeeNumber) {

        Employee employee = employeeRepository.findById(employeeNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + employeeNumber
                ));

        return employeeMapper.toResponseDTO(employee);
    }

    // API 3: Get all managers
    @Override
    @Transactional(readOnly = true)
    public List<ManagerResponseDTO> getAllManagers() {

        List<Employee> employees = employeeRepository.findAll();

        Set<Integer> managerIds = new HashSet<>();

        // Find employee numbers who are managers
        for (Employee employee : employees) {

            if (employee.getManager() != null) {
                managerIds.add(employee.getManager().getEmployeeNumber());
            }
        }

        List<ManagerResponseDTO> managers = new ArrayList<>();

        // Prepare manager response
        for (Employee employee : employees) {

            if (managerIds.contains(employee.getEmployeeNumber())) {
                managers.add(employeeMapper.toManagerDTO(employee));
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

        Office office = findOffice(requestDTO.getOfficeCode());
        Employee manager = resolveManager(nextEmployeeNumber, requestDTO.getManagerNumber());

        Employee employee = employeeMapper.toEntity(
                requestDTO,
                nextEmployeeNumber,
                office,
                manager
        );

        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.toResponseDTO(savedEmployee);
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

        Office office = findOffice(requestDTO.getOfficeCode());
        Employee manager = resolveManager(employeeNumber, requestDTO.getManagerNumber());

        employeeMapper.updateEntityFromDTO(requestDTO, employee, office, manager);

        Employee updatedEmployee = employeeRepository.save(employee);

        return employeeMapper.toResponseDTO(updatedEmployee);
    }

    private Office findOffice(String rawOfficeCode) {
        String officeCode = rawOfficeCode.trim();
        return officeRepository.findById(officeCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Office not found with code: " + officeCode
                ));
    }

    private Employee resolveManager(Integer employeeNumber, Integer managerNumber) {
        if (managerNumber == null) {
            return null;
        }
        if (employeeNumber.equals(managerNumber)) {
            throw new IllegalArgumentException(
                    "Employee cannot be their own manager"
            );
        }
        return employeeRepository.findById(managerNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Manager not found with ID: " + managerNumber
                ));
    }
}
