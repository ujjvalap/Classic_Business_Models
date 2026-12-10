package com.classicbusinessmodel.classicbusinessmodel.service.impl;

import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;
import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import com.classicbusinessmodel.classicbusinessmodel.exception.OfficeNotFoundException;
import com.classicbusinessmodel.classicbusinessmodel.mapper.EmployeeMapper;
import com.classicbusinessmodel.classicbusinessmodel.mapper.OfficeMapper;
import com.classicbusinessmodel.classicbusinessmodel.repository.EmployeeRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.OfficeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OfficeServiceImplTest {

    @Mock
    private OfficeRepository officeRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    private OfficeServiceImpl officeService;

    @BeforeEach
    void setUp() {
        officeService = new OfficeServiceImpl(
                officeRepository,
                new OfficeMapper(),
                employeeRepository,
                new EmployeeMapper()
        );
    }

    @Test
    void getEmployeesByOfficeCodeReturnsMappedEmployeesForOffice() {
        Office office = new Office();
        office.setOfficeCode("1");
        office.setCity("San Francisco");

        Employee manager = new Employee();
        manager.setEmployeeNumber(1002);
        manager.setFirstName("Diane");
        manager.setLastName("Murphy");
        manager.setOffice(office);

        Employee rep = new Employee();
        rep.setEmployeeNumber(1165);
        rep.setFirstName("Leslie");
        rep.setLastName("Jennings");
        rep.setExtension("x3291");
        rep.setEmail("ljennings@classicmodelcars.com");
        rep.setJobTitle("Sales Rep");
        rep.setOffice(office);
        rep.setManager(manager);

        when(officeRepository.existsById("1")).thenReturn(true);
        when(employeeRepository.findByOffice_OfficeCodeOrderByEmployeeNumberAsc("1"))
                .thenReturn(List.of(manager, rep));

        List<EmployeeResponseDTO> result = officeService.getEmployeesByOfficeCode("1");

        assertEquals(2, result.size());
        assertEquals(1002, result.get(0).getEmployeeNumber());
        assertNull(result.get(0).getManagerName());
        assertEquals(1165, result.get(1).getEmployeeNumber());
        assertEquals("San Francisco", result.get(1).getOfficeCity());
        assertEquals("Diane Murphy", result.get(1).getManagerName());
    }

    @Test
    void getEmployeesByOfficeCodeReturnsEmptyListWhenOfficeHasNoEmployees() {
        when(officeRepository.existsById("8")).thenReturn(true);
        when(employeeRepository.findByOffice_OfficeCodeOrderByEmployeeNumberAsc("8"))
                .thenReturn(List.of());

        List<EmployeeResponseDTO> result = officeService.getEmployeesByOfficeCode("8");

        assertTrue(result.isEmpty());
    }

    @Test
    void getEmployeesByOfficeCodeThrowsWhenOfficeDoesNotExist() {
        when(officeRepository.existsById("999")).thenReturn(false);

        assertThrows(
                OfficeNotFoundException.class,
                () -> officeService.getEmployeesByOfficeCode("999")
        );
        verifyNoInteractions(employeeRepository);
    }
}
