
package com.classicbusinessmodel.classicbusinessmodel.dto.customer;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CustomerRequest {

    @NotNull(message = "Customer number is required")
    @Positive(message = "Customer number must be positive")
    private Integer customerNumber;

    @NotBlank(message = "Customer name is required")
    @Size(max = 50)
    private String customerName;

    @NotBlank(message = "Contact last name is required")
    @Size(max = 50)
    private String contactLastName;

    @NotBlank(message = "Contact first name is required")
    @Size(max = 50)
    private String contactFirstName;

    @NotBlank(message = "Phone is required")
    @Size(max = 50)
    private String phone;

    @NotBlank(message = "Address line 1 is required")
    @Size(max = 50)
    private String addressLine1;

    @Size(max = 50)
    private String addressLine2;

    @NotBlank(message = "City is required")
    @Size(max = 50)
    private String city;

    @Size(max = 50)
    private String state;

    @Size(max = 15)
    private String postalCode;

    @NotBlank(message = "Country is required")
    @Size(max = 50)
    private String country;

    @Positive(message = "Sales representative number must be positive")
    private Integer salesRepEmployeeNumber;

    @DecimalMin(value = "0.0", message = "Credit limit cannot be negative")
    @Digits(integer = 8, fraction = 2,
            message = "Credit limit must have maximum 8 integer digits and 2 decimal places")
    private BigDecimal creditLimit;
}
