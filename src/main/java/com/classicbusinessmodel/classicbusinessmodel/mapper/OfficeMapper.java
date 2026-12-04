
package com.classicbusinessmodel.classicbusinessmodel.mapper;

import com.classicbusinessmodel.classicbusinessmodel.DTO.Office.OfficeRequest;
import com.classicbusinessmodel.classicbusinessmodel.DTO.Office.OfficeResponse;
import com.classicbusinessmodel.classicbusinessmodel.entity.OfficeEntity;
import org.springframework.stereotype.Component;

@Component
public class OfficeMapper {

    public OfficeEntity toEntity(OfficeRequest request) {

        OfficeEntity office = new OfficeEntity();

        office.setOfficeCode(request.getOfficeCode());
        office.setCity(request.getCity());
        office.setPhone(request.getPhone());
        office.setAddressLine1(request.getAddressLine1());
        office.setAddressLine2(request.getAddressLine2());
        office.setState(request.getState());
        office.setCountry(request.getCountry());
        office.setPostalCode(request.getPostalCode());
        office.setTerritory(request.getTerritory());

        return office;
    }

    public OfficeResponse toResponse(OfficeEntity office) {

        OfficeResponse response = new OfficeResponse();

        response.setOfficeCode(office.getOfficeCode());
        response.setCity(office.getCity());
        response.setPhone(office.getPhone());
        response.setAddressLine1(office.getAddressLine1());
        response.setAddressLine2(office.getAddressLine2());
        response.setState(office.getState());
        response.setCountry(office.getCountry());
        response.setPostalCode(office.getPostalCode());
        response.setTerritory(office.getTerritory());

        return response;
    }
}
