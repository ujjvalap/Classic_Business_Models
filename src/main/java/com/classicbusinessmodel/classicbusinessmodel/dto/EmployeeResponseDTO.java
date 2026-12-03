package com.classicbusinessmodel.classicbusinessmodel.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeResponseDTO {
    private Integer employeeNumber;
    private String firstName;
    private String lastName;
    private String extension;
    private String email;
    private String jobTitle;
    private String officeCode;
    private String officeCity;
    private Integer managerNumber;
    private String managerName;
}