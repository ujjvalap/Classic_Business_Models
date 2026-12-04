
package com.classicbusinessmodel.classicbusinessmodel.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class EmployeeRequestDTO {

    @NotBlank(message = "First name is required")
    @Size(max = 50)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50)
    private String lastName;

    @NotBlank(message = "Extension is required")
    @Size(max = 10)
    private String extension;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    @Size(max = 100)
    private String email;

    @NotBlank(message = "Job title is required")
    @Size(max = 50)
    private String jobTitle;

    // Office selected from dropdown
    @NotBlank(message = "Please select an office")
    private String officeCode;

    // Optional reporting manager
    private Integer managerNumber;
}
