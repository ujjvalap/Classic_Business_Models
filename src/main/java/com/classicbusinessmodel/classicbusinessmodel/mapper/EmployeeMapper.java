package com.classicbusinessmodel.classicbusinessmodel.mapper;

import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.ManagerResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;
import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import org.springframework.stereotype.Component;

/**
 * Maps between Employee entities and employee/manager DTOs.
 */
@Component
public class EmployeeMapper {

    /**
     * Converts an {@link Employee} entity to an {@link EmployeeResponseDTO}.
     */
    public EmployeeResponseDTO toResponseDTO(Employee employee) {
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

        dto.setManagerName(formatFullName(employee.getManager()));

        return dto;
    }

    /**
     * Converts a manager {@link Employee} entity to a {@link ManagerResponseDTO}.
     */
    public ManagerResponseDTO toManagerDTO(Employee employee) {
        ManagerResponseDTO dto = new ManagerResponseDTO();
        dto.setEmployeeNumber(employee.getEmployeeNumber());
        dto.setManagerName(formatFullName(employee));
        return dto;
    }

    /**
     * Creates a new {@link Employee} entity from a request DTO and resolved associations.
     */
    public Employee toEntity(
            EmployeeRequestDTO requestDTO,
            Integer employeeNumber,
            Office office,
            Employee manager) {

        Employee employee = new Employee();
        employee.setEmployeeNumber(employeeNumber);
        updateEntityFromDTO(requestDTO, employee, office, manager);
        return employee;
    }

    /**
     * Updates an existing {@link Employee} entity in place from a request DTO.
     */
    public void updateEntityFromDTO(
            EmployeeRequestDTO requestDTO,
            Employee employee,
            Office office,
            Employee manager) {

        employee.setFirstName(requestDTO.getFirstName().trim());
        employee.setLastName(requestDTO.getLastName().trim());
        employee.setExtension(requestDTO.getExtension().trim());
        employee.setEmail(requestDTO.getEmail().trim());
        employee.setJobTitle(requestDTO.getJobTitle().trim());
        employee.setOffice(office);
        employee.setManager(manager);
    }

    private String formatFullName(Employee employee) {
        if (employee == null) {
            return null;
        }
        return employee.getFirstName() + " " + employee.getLastName();
    }
}
