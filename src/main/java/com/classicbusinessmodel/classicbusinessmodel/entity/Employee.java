package com.classicbusinessmodel.classicbusinessmodel.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @Column(name = "employeeNumber")
    private Integer employeeNumber;

    private String lastName;
    private String firstName;
    private String extension;
    private String email;
    private String jobTitle;

    // Employee belongs to one Office
    @ManyToOne
    @JoinColumn(name = "officeCode")
    private Office office;

    // Employee reports to another Employee
    @ManyToOne
    @JoinColumn(name = "reportsTo")
    private Employee manager;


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

    public Office getOffice() {
        return office;
    }

    public void setOffice(Office office) {
        this.office = office;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }
}
