
package com.classicbusinessmodel.classicbusinessmodel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "offices")
public class OfficeEntity {

    @Id
    @NotBlank(message = "Office code is required")
    @Size(max = 10, message = "Office code cannot exceed 10 characters")
    @Column(name = "officeCode", nullable = false, length = 10)
    private String officeCode;

    @NotBlank(message = "City is required")
    @Size(max = 50, message = "City cannot exceed 50 characters")
    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @NotBlank(message = "Phone is required")
    @Size(max = 50, message = "Phone cannot exceed 50 characters")
    @Column(name = "phone", nullable = false, length = 50)
    private String phone;

    @NotBlank(message = "Address line 1 is required")
    @Size(max = 50, message = "Address line 1 cannot exceed 50 characters")
    @Column(name = "addressLine1", nullable = false, length = 50)
    private String addressLine1;

    @Size(max = 50, message = "Address line 2 cannot exceed 50 characters")
    @Column(name = "addressLine2", length = 50)
    private String addressLine2;

    @Size(max = 50, message = "State cannot exceed 50 characters")
    @Column(name = "state", length = 50)
    private String state;

    @NotBlank(message = "Country is required")
    @Size(max = 50, message = "Country cannot exceed 50 characters")
    @Column(name = "country", nullable = false, length = 50)
    private String country;

    @NotBlank(message = "Postal code is required")
    @Size(max = 15, message = "Postal code cannot exceed 15 characters")
    @Column(name = "postalCode", nullable = false, length = 15)
    private String postalCode;

    @NotBlank(message = "Territory is required")
    @Size(max = 10, message = "Territory cannot exceed 10 characters")
    @Column(name = "territory", nullable = false, length = 10)
    private String territory;

    public OfficeEntity() {
    }

    public String getOfficeCode() {
        return officeCode;
    }

    public void setOfficeCode(String officeCode) {
        this.officeCode = officeCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getTerritory() {
        return territory;
    }

    public void setTerritory(String territory) {
        this.territory = territory;
    }
}
