
package com.classicbusinessmodel.classicbusinessmodel.controller;

import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeRequest;
import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeResponse;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.service.OfficeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/offices")
public class OfficeController {

    private final OfficeService officeService;

    public OfficeController(OfficeService officeService) {
        this.officeService = officeService;
    }

    @PostMapping
    public ResponseEntity<OfficeResponse> createOffice(
            @Valid @RequestBody OfficeRequest request) {

        OfficeResponse response = officeService.createOffice(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<OfficeResponse>> getAllOffices() {

        return ResponseEntity.ok(officeService.getAllOffices());
    }

    @GetMapping("/{officeCode}")
    public ResponseEntity<OfficeResponse> getOfficeByCode(
            @PathVariable String officeCode) {

        return ResponseEntity.ok(
                officeService.getOfficeByCode(officeCode)
        );
    }

    @GetMapping("/{officeCode}/employees")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesByOfficeCode(
            @PathVariable String officeCode) {

        return ResponseEntity.ok(
                officeService.getEmployeesByOfficeCode(officeCode)
        );
    }

    @PutMapping("/{officeCode}")
    public ResponseEntity<OfficeResponse> updateOffice(
            @PathVariable String officeCode,
            @Valid @RequestBody OfficeRequest request) {

        return ResponseEntity.ok(
                officeService.updateOffice(officeCode, request)
        );
    }
}
