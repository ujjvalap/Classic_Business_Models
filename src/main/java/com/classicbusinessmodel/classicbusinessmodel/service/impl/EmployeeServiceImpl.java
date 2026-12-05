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
import java.util.ArrayList;
import java.util.List;
import com.classicbusinessmodel.classicbusinessmodel.dto.ManagerResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.repository.OfficeRepository;
import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import com.classicbusinessmodel.classicbusinessmodel.dto.EmployeeRequestDTO;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final OfficeRepository officeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository , OfficeRepository officeRepository) {

        this.employeeRepository = employeeRepository;
        this.officeRepository=officeRepository;
    }

    //  Get all employees with search and pagination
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


    //  Get employee by employee number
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



    // API 4: Get All Managers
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




    // API 5: Add Employee
    @Override
    @Transactional
    public EmployeeResponseDTO addEmployee(EmployeeRequestDTO requestDTO) {

        Employee employee = new Employee();

        // Generate employee number
        Employee lastEmployee =
                employeeRepository.findTopByOrderByEmployeeNumberDesc();

        Integer nextEmployeeNumber = (lastEmployee == null)
                ? 1001
                : lastEmployee.getEmployeeNumber() + 1;

        employee.setEmployeeNumber(nextEmployeeNumber);



//        Deubug
        System.out.println("Manager ID received: " +
                requestDTO.getManagerNumber());

        System.out.println("Manager exists: " +
                employeeRepository.existsById(requestDTO.getManagerNumber()));

//        Temp



        // Set employee details
        employee.setFirstName(requestDTO.getFirstName());
        employee.setLastName(requestDTO.getLastName());
        employee.setExtension(requestDTO.getExtension());
        employee.setEmail(requestDTO.getEmail());
        employee.setJobTitle(requestDTO.getJobTitle());

        // Find and set office
        Office office = officeRepository.findById(requestDTO.getOfficeCode())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Office not found with code: " + requestDTO.getOfficeCode()
                ));

        employee.setOffice(office);

        // Find and set manager
        if (requestDTO.getManagerNumber() != null) {

            if (nextEmployeeNumber.equals(requestDTO.getManagerNumber())) {
                throw new IllegalArgumentException(
                        "Employee cannot be their own manager"
                );
            }

            System.out.println("Manager ID received: " + requestDTO.getManagerNumber());
            System.out.println("Manager exists: " +
                    employeeRepository.existsById(requestDTO.getManagerNumber()));

            Employee manager = employeeRepository.findById(
                    requestDTO.getManagerNumber()
            ).orElseThrow(() -> new ResourceNotFoundException(
                    "Manager not found with ID: " + requestDTO.getManagerNumber()
            ));

            employee.setManager(manager);
        }

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(savedEmployee);


    }


    // API 6: Update Employee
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
        System.out.println("Database: " +
                employeeRepository.count());

        System.out.println("Employee 1002 exists: " +
                employeeRepository.existsById(1002));
        // Update employee details
        employee.setFirstName(requestDTO.getFirstName());
        employee.setLastName(requestDTO.getLastName());
        employee.setExtension(requestDTO.getExtension());
        employee.setEmail(requestDTO.getEmail());
        employee.setJobTitle(requestDTO.getJobTitle());

        // Update office
        Office office = officeRepository.findById(requestDTO.getOfficeCode())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Office not found with code: " + requestDTO.getOfficeCode()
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
                    "Manager not found with ID: " + requestDTO.getManagerNumber()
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