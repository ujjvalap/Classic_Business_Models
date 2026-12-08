package com.classicbusinessmodel.classicbusinessmodel.service.impl;

import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeRequest;
import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeResponse;
import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import com.classicbusinessmodel.classicbusinessmodel.exception.OfficeNotFoundException;
import com.classicbusinessmodel.classicbusinessmodel.mapper.OfficeMapper;
import com.classicbusinessmodel.classicbusinessmodel.repository.OfficeRepository;
import com.classicbusinessmodel.classicbusinessmodel.service.OfficeService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OfficeServiceImpl implements OfficeService {

    private final OfficeRepository officeRepository;
    private final OfficeMapper mapper;

    public OfficeServiceImpl(OfficeRepository officeRepository, OfficeMapper mapper) {
        this.officeRepository = officeRepository;
        this.mapper = mapper;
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
