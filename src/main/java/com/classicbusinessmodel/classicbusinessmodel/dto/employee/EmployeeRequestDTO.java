
package com.classicbusinessmodel.classicbusinessmodel.dto.employee;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class EmployeeRequestDTO {

    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name cannot exceed 50 characters")
    @Pattern(
            regexp = "^[\\p{L}][\\p{L} .'-]*$",
            message = "First name contains invalid characters"
    )
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name cannot exceed 50 characters")
    @Pattern(
            regexp = "^[\\p{L}][\\p{L} .'-]*$",
            message = "Last name contains invalid characters"
    )
    private String lastName;

    @NotBlank(message = "Extension is required")
    @Size(max = 10, message = "Extension cannot exceed 10 characters")
    @Pattern(
            regexp = "^[a-zA-Z0-9]+$",
            message = "Extension can contain only letters and numbers"
    )
    private String extension;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    private String email;

    @NotBlank(message = "Job title is required")
    @Size(max = 50, message = "Job title cannot exceed 50 characters")
    private String jobTitle;

    @NotBlank(message = "Please select an office")
    @Size(max = 10, message = "Office code cannot exceed 10 characters")
    private String officeCode;

    // Optional reporting manager
    @Positive(message = "Manager number must be positive")
    private Integer managerNumber;
}
