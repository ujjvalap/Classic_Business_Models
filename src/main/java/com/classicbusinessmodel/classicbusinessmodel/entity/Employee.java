package com.classicbusinessmodel.classicbusinessmodel.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
public class Employee {
    @Id
    @NotNull(message = "Employee number is required")
    @Positive(message = "Employee number must be positive")
    @Column(name = "employeeNumber", nullable = false)
    private Integer employeeNumber;


    @NotBlank(message = "Last name is required")
    @Size(max = 50)
    @Column(name = "lastName", nullable = false, length = 50)
    private String lastName;

    @NotBlank(message = "First name is required")
    @Size(max = 50)
    @Column(name = "firstName", nullable = false, length = 50)
    private String firstName;

    @NotBlank(message = "Extension is required")
    @Size(max = 10)
    @Column(name = "extension", nullable = false, length = 10)
    private String extension;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email")
    @Size(max = 100)
    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @NotBlank(message = "Job title is required")
    @Size(max = 50)
    @Column(name = "jobTitle", nullable = false, length = 50)
    private String jobTitle;

    // Many employees belong to one office
    @NotNull(message = "Please select an office")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "officeCode", nullable = false)
    private Office office;

    // An employee can report to another employee
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reportsTo")
    private Employee manager;


}
