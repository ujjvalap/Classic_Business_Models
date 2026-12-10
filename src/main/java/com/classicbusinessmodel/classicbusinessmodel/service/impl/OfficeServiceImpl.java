package com.classicbusinessmodel.classicbusinessmodel.service.impl;

import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeRequest;
import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeResponse;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import com.classicbusinessmodel.classicbusinessmodel.exception.OfficeNotFoundException;
import com.classicbusinessmodel.classicbusinessmodel.mapper.EmployeeMapper;
import com.classicbusinessmodel.classicbusinessmodel.mapper.OfficeMapper;
import com.classicbusinessmodel.classicbusinessmodel.repository.EmployeeRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.OfficeRepository;
import com.classicbusinessmodel.classicbusinessmodel.service.OfficeService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OfficeServiceImpl implements OfficeService {

    private final OfficeRepository officeRepository;
    private final OfficeMapper mapper;
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public OfficeServiceImpl(
            OfficeRepository officeRepository,
            OfficeMapper mapper,
            EmployeeRepository employeeRepository,
            EmployeeMapper employeeMapper) {
        this.officeRepository = officeRepository;
        this.mapper = mapper;
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public OfficeResponse createOffice(OfficeRequest request) {

        Office office = mapper.toEntity(request);

        if (officeRepository.existsById(office.getOfficeCode())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Office already exists"
            );
        }

        Office savedOffice = officeRepository.save(office);

        return mapper.toResponse(savedOffice);
    }

    @Override
    public List<OfficeResponse> getAllOffices() {

        return officeRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public OfficeResponse getOfficeByCode(String officeCode) {

        Office office = officeRepository.findById(officeCode)
                .orElseThrow(() ->
                        new OfficeNotFoundException(
                                "Office not found with code: " + officeCode
                        )
                );

        return mapper.toResponse(office);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> getEmployeesByOfficeCode(String officeCode) {

        if (!officeRepository.existsById(officeCode)) {
            throw new OfficeNotFoundException(
                    "Office not found with code: " + officeCode
            );
        }

        return employeeRepository
                .findByOffice_OfficeCodeOrderByEmployeeNumberAsc(officeCode)
                .stream()
                .map(employeeMapper::toResponseDTO)
                .toList();
    }

    @Override
    public OfficeResponse updateOffice(String officeCode, OfficeRequest request) {

        Office existingOffice = officeRepository.findById(officeCode)
                .orElseThrow(() ->
                        new OfficeNotFoundException(
                                "Office not found with code: " + officeCode
                        )
                );

        existingOffice.setCity(request.getCity());
        existingOffice.setPhone(request.getPhone());
        existingOffice.setAddressLine1(request.getAddressLine1());
        existingOffice.setAddressLine2(request.getAddressLine2());
        existingOffice.setState(request.getState());
        existingOffice.setCountry(request.getCountry());
        existingOffice.setPostalCode(request.getPostalCode());
        existingOffice.setTerritory(request.getTerritory());

        Office updatedOffice = officeRepository.save(existingOffice);

        return mapper.toResponse(updatedOffice);
    }
}
