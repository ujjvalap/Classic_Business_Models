package com.classicbusinessmodel.classicbusinessmodel.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "offices")
@Getter
@Setter
@NoArgsConstructor
public class Office {

    @Id
    @NotBlank(message = "Office code is required")
    @Size(max = 10, message = "Office code must not exceed 10 characters")
    @Column(name = "officeCode", nullable = false, length = 10)
    private String officeCode;

    @NotBlank(message = "City is required")
    @Size(max = 50)
    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @NotBlank(message = "Phone number is required")
    @Size(max = 50)
    @Column(name = "phone", nullable = false, length = 50)
    private String phone;

    @NotBlank(message = "Address line 1 is required")
    @Size(max = 50)
    @Column(name = "addressLine1", nullable = false, length = 50)
    private String addressLine1;

    @Size(max = 50)
    @Column(name = "addressLine2", length = 50)
    private String addressLine2;

    @Size(max = 50)
    @Column(name = "state", length = 50)
    private String state;

    @NotBlank(message = "Country is required")
    @Size(max = 50)
    @Column(name = "country", nullable = false, length = 50)
    private String country;

    @NotBlank(message = "Postal code is required")
    @Size(max = 15)
    @Column(name = "postalCode", nullable = false, length = 15)
    private String postalCode;

    @NotBlank(message = "Territory is required")
    @Size(max = 10)
    @Column(name = "territory", nullable = false, length = 10)
    private String territory;

    // One office can have many employees (Lazy loading)
    @OneToMany(mappedBy = "office", fetch = FetchType.LAZY)
    private List<Employee> employees = new ArrayList<>();
}

