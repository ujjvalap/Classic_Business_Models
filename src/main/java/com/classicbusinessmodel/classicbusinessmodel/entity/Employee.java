
package com.classicbusinessmodel.classicbusinessmodel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @NotNull(message = "Employee number is required")
    @Positive(message = "Employee number must be positive")
    @Column(name = "employeeNumber")
    private Integer employeeNumber;

    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name cannot exceed 50 characters")
    @Column(name = "lastName")
    private String lastName;

    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name cannot exceed 50 characters")
    @Column(name = "firstName")
    private String firstName;

    @NotBlank(message = "Extension is required")
    @Size(max = 10, message = "Extension cannot exceed 10 characters")
    @Column(name = "extension")
    private String extension;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    @Column(name = "email")
    private String email;

    @NotBlank(message = "Job title is required")
    @Size(max = 50, message = "Job title cannot exceed 50 characters")
    @Column(name = "jobTitle")
    private String jobTitle;

    // Employee belongs to one Office
    @NotNull(message = "Please select an office")
    @ManyToOne
    @JoinColumn(name = "officeCode")
    private OfficeEntity office;

    // Employee reports to another Employee
    @ManyToOne
    @JoinColumn(name = "reportsTo")
    private Employee manager;

    // Default constructor
    public Employee() {
    }

    // Getters and Setters

    public Integer getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(Integer employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public OfficeEntity getOffice() {
        return office;
    }

    public void setOffice(OfficeEntity office) {
        this.office = office;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }
}
