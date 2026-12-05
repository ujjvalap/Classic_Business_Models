package com.classicbusinessmodel.classicbusinessmodel.dto.employee;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeResponseDTO {

    // Employee information
    private Integer employeeNumber;
    private String firstName;
    private String lastName;
    private String extension;
    private String email;
    private String jobTitle;

    // Display office city instead of office code
    private String officeCity;

    // Display manager name instead of manager number
    private String managerName;
}
