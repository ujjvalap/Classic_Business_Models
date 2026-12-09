package com.classicbusinessmodel.classicbusinessmodel.mapper;

import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeRequestDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.ManagerResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.Employee;
import com.classicbusinessmodel.classicbusinessmodel.entity.Office;
import com.classicbusinessmodel.classicbusinessmodel.exception.ResourceNotFoundException;
import com.classicbusinessmodel.classicbusinessmodel.repository.EmployeeRepository;
import com.classicbusinessmodel.classicbusinessmodel.repository.OfficeRepository;
import com.classicbusinessmodel.classicbusinessmodel.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeMapperAndServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private OfficeRepository officeRepository;

    private EmployeeMapper employeeMapper;
    private EmployeeServiceImpl employeeService;

    @BeforeEach
    void setUp() {
        employeeMapper = new EmployeeMapper();
        employeeService = new EmployeeServiceImpl(
                employeeRepository,
                officeRepository,
                employeeMapper
        );
    }

    @Test
    void mapperConvertsToEntityAndResponseDTO() {
        Office office = new Office();
        office.setOfficeCode("1");
        office.setCity("San Francisco");

        Employee manager = new Employee();
        manager.setEmployeeNumber(1002);
        manager.setFirstName("Diane");
        manager.setLastName("Murphy");

        EmployeeRequestDTO request = new EmployeeRequestDTO();
        request.setFirstName(" Alice ");
        request.setLastName(" Smith ");
        request.setExtension(" x101 ");
        request.setEmail(" alice@classicmodelcars.com ");
        request.setJobTitle(" Sales Rep ");
        request.setOfficeCode("1");
        request.setManagerNumber(1002);

        Employee entity = employeeMapper.toEntity(request, 1703, office, manager);
        assertEquals(1703, entity.getEmployeeNumber());
        assertEquals("Alice", entity.getFirstName());
        assertEquals("Smith", entity.getLastName());
        assertEquals("x101", entity.getExtension());
        assertEquals("alice@classicmodelcars.com", entity.getEmail());
        assertEquals("Sales Rep", entity.getJobTitle());
        assertSame(office, entity.getOffice());
        assertSame(manager, entity.getManager());

        EmployeeResponseDTO response = employeeMapper.toResponseDTO(entity);
        assertEquals(1703, response.getEmployeeNumber());
        assertEquals("Alice", response.getFirstName());
        assertEquals("Smith", response.getLastName());
        assertEquals("San Francisco", response.getOfficeCity());
        assertEquals("Diane Murphy", response.getManagerName());

        ManagerResponseDTO managerDTO = employeeMapper.toManagerDTO(manager);
        assertEquals(1002, managerDTO.getEmployeeNumber());
        assertEquals("Diane Murphy", managerDTO.getManagerName());
    }

    @Test
    void addEmployeeAssignsNextNumberAndMapsResponse() {
        Office office = new Office();
        office.setOfficeCode("1");
        office.setCity("San Francisco");

        Employee lastEmployee = new Employee();
        lastEmployee.setEmployeeNumber(1702);

        Employee manager = new Employee();
        manager.setEmployeeNumber(1002);
        manager.setFirstName("Diane");
        manager.setLastName("Murphy");

        EmployeeRequestDTO request = new EmployeeRequestDTO();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setExtension("x999");
        request.setEmail("john.doe@classicmodelcars.com");
        request.setJobTitle("Sales Rep");
        request.setOfficeCode("1");
        request.setManagerNumber(1002);

        when(employeeRepository.existsByEmailIgnoreCase("john.doe@classicmodelcars.com"))
                .thenReturn(false);
        when(employeeRepository.findTopByOrderByEmployeeNumberDesc())
                .thenReturn(lastEmployee);
        when(officeRepository.findById("1"))
                .thenReturn(Optional.of(office));
        when(employeeRepository.findById(1002))
                .thenReturn(Optional.of(manager));
        when(employeeRepository.save(any(Employee.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        EmployeeResponseDTO result = employeeService.addEmployee(request);

        assertEquals(1703, result.getEmployeeNumber());
        assertEquals("John", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("San Francisco", result.getOfficeCity());
        assertEquals("Diane Murphy", result.getManagerName());
    }

    @Test
    void addEmployeeThrowsConflictOnDuplicateEmail() {
        EmployeeRequestDTO request = new EmployeeRequestDTO();
        request.setEmail("dup@classicmodelcars.com");

        when(employeeRepository.existsByEmailIgnoreCase("dup@classicmodelcars.com"))
                .thenReturn(true);

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> employeeService.addEmployee(request)
        );
        assertEquals(HttpStatus.CONFLICT, ex.getStatusCode());
    }

    @Test
    void addEmployeeThrowsNotFoundOnMissingOffice() {
        EmployeeRequestDTO request = new EmployeeRequestDTO();
        request.setEmail("new@classicmodelcars.com");
        request.setOfficeCode("99");

        when(employeeRepository.existsByEmailIgnoreCase("new@classicmodelcars.com"))
                .thenReturn(false);
        when(employeeRepository.findTopByOrderByEmployeeNumberDesc())
                .thenReturn(null);
        when(officeRepository.findById("99"))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.addEmployee(request)
        );
    }

    @Test
    void addEmployeeRejectsSelfAsManager() {
        Office office = new Office();
        office.setOfficeCode("1");
        office.setCity("San Francisco");

        EmployeeRequestDTO request = new EmployeeRequestDTO();
        request.setEmail("self@classicmodelcars.com");
        request.setOfficeCode("1");
        request.setManagerNumber(1001);

        when(employeeRepository.existsByEmailIgnoreCase("self@classicmodelcars.com"))
                .thenReturn(false);
        when(employeeRepository.findTopByOrderByEmployeeNumberDesc())
                .thenReturn(null);
        when(officeRepository.findById("1"))
                .thenReturn(Optional.of(office));

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.addEmployee(request)
        );
    }
}
