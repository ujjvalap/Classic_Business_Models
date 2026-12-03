package com.classicbusinessmodel.classicbusinessmodel.service.impl;

import java.util.List;
import java.util.ArrayList;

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

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();

        List<EmployeeResponseDTO> employeeList = new ArrayList<>();

        for (Employee employee : employees) {

            EmployeeResponseDTO dto = new EmployeeResponseDTO();

            dto.setEmployeeNumber(employee.getEmployeeNumber());
            dto.setFirstName(employee.getFirstName());
            dto.setLastName(employee.getLastName());
            dto.setExtension(employee.getExtension());
            dto.setEmail(employee.getEmail());
            dto.setJobTitle(employee.getJobTitle());

            if (employee.getOffice() != null) {
                dto.setOfficeCode(employee.getOffice().getOfficeCode());
                dto.setOfficeCity(employee.getOffice().getCity());
            }

            if (employee.getManager() != null) {
                dto.setManagerNumber(employee.getManager().getEmployeeNumber());

                dto.setManagerName(
                        employee.getManager().getFirstName() + " " +
                                employee.getManager().getLastName()
                );
            }

            employeeList.add(dto);
        }

        return employeeList;
    }
}
