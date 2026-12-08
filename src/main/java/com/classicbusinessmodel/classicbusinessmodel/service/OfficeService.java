
package com.classicbusinessmodel.classicbusinessmodel.service;

import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeRequest;
import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeResponse;

import java.util.List;

public interface OfficeService {

    OfficeResponse createOffice(OfficeRequest request);

    List<OfficeResponse> getAllOffices();

    OfficeResponse getOfficeByCode(String officeCode);

    OfficeResponse updateOffice(String officeCode, OfficeRequest request);
}
