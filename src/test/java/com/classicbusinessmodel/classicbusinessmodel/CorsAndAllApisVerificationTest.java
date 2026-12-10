package com.classicbusinessmodel.classicbusinessmodel;

import com.classicbusinessmodel.classicbusinessmodel.config.CorsConfig;
import com.classicbusinessmodel.classicbusinessmodel.controller.*;
import com.classicbusinessmodel.classicbusinessmodel.dto.Office.OfficeResponse;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.EmployeeResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.employee.ManagerResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductDetailsDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.product.ProductResponseDTO;
import com.classicbusinessmodel.classicbusinessmodel.dto.productlines.ProductLineDTO;
import com.classicbusinessmodel.classicbusinessmodel.entity.Customer;
import com.classicbusinessmodel.classicbusinessmodel.entity.Order;
import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetails;
import com.classicbusinessmodel.classicbusinessmodel.entity.OrderDetailsId;
import com.classicbusinessmodel.classicbusinessmodel.exception.GlobalExceptionHandler;
import com.classicbusinessmodel.classicbusinessmodel.exception.OfficeNotFoundException;
import com.classicbusinessmodel.classicbusinessmodel.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {
        CustomerController.class,
        EmployeeController.class,
        OfficeController.class,
        OrderController.class,
        OrderDetailsController.class,
        ProductController.class,
        ProductLineController.class
})
@Import({CorsConfig.class, GlobalExceptionHandler.class})
class CorsAndAllApisVerificationTest {

    private static final String ALLOWED_ORIGIN = "http://localhost:8080";
    private static final String OTHER_ORIGIN = "http://localhost:8081";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerService customerService;

    @MockitoBean
    private EmployeeService employeeService;

    @MockitoBean
    private OfficeService officeService;

    @MockitoBean
    private OrderService orderService;

    @MockitoBean
    private OrderDetailsService orderDetailsService;

    @MockitoBean
    private ProductService productService;

    @MockitoBean
    private ProductLineService productLineService;

    @Test
    void corsPreflightAndActualRequestsSucceedAcrossAllApisFor8080() throws Exception {
        Customer customer = new Customer();
        customer.setCustomerNumber(103);
        customer.setCustomerName("Atelier graphique");

        EmployeeResponseDTO emp = new EmployeeResponseDTO();
        emp.setEmployeeNumber(1002);
        emp.setFirstName("Diane");
        emp.setLastName("Murphy");

        ManagerResponseDTO mgr = new ManagerResponseDTO();
        mgr.setEmployeeNumber(1002);
        mgr.setManagerName("Diane Murphy");

        OfficeResponse office = new OfficeResponse();
        office.setOfficeCode("1");
        office.setCity("San Francisco");

        Order order = new Order();
        order.setOrderNumber(10100);
        order.setCustomerNumber(103);
        order.setOrderDate(LocalDate.of(2003, 1, 6));
        order.setRequiredDate(LocalDate.of(2003, 1, 13));
        order.setStatus("Shipped");

        OrderDetails details = new OrderDetails();
        details.setId(new OrderDetailsId(10100, "S18_1749"));
        details.setQuantityOrdered(30);
        details.setPriceEach(new BigDecimal("136.00"));
        details.setOrderLineNumber((short) 3);

        ProductResponseDTO product = new ProductResponseDTO();
        product.setProductCode("S10_1678");
        product.setProductName("1969 Harley Davidson Ultimate Chopper");

        ProductDetailsDTO productDetails = new ProductDetailsDTO();
        productDetails.setProductCode("S10_1678");
        productDetails.setProductName("1969 Harley Davidson Ultimate Chopper");

        ProductLineDTO productLine = new ProductLineDTO();
        productLine.setProductLine("Classic Cars");

        when(customerService.getAllCustomers()).thenReturn(List.of(customer));
        when(customerService.searchByCustomerName(anyString())).thenReturn(List.of(customer));
        when(customerService.searchByCustomerNumber(103)).thenReturn(customer);
        when(customerService.getTotalCustomerCount()).thenReturn(122L);
        when(customerService.filterByCustomerNumberRange(anyInt(), anyInt())).thenReturn(List.of(customer));
        when(customerService.addCustomer(any())).thenReturn(customer);
        when(customerService.updateCustomer(eq(103), any())).thenReturn(customer);

        when(employeeService.getAllEmployees(anyString(), any(Pageable.class))).thenReturn(new PageImpl<>(List.of(emp)));
        when(employeeService.getEmployeeById(1002)).thenReturn(emp);
        when(employeeService.getAllManagers()).thenReturn(List.of(mgr));
        when(employeeService.addEmployee(any())).thenReturn(emp);
        when(employeeService.updateEmployee(eq(1002), any())).thenReturn(emp);

        when(officeService.getAllOffices()).thenReturn(List.of(office));
        when(officeService.getOfficeByCode("1")).thenReturn(office);
        when(officeService.getEmployeesByOfficeCode("1")).thenReturn(List.of(emp));
        when(officeService.createOffice(any())).thenReturn(office);
        when(officeService.updateOffice(eq("1"), any())).thenReturn(office);

        when(orderService.getAllOrders()).thenReturn(List.of(order));
        when(orderService.getOrderById(10100)).thenReturn(order);
        when(orderService.getOrdersByCustomerNumber(103)).thenReturn(List.of(order));
        when(orderService.getOrdersByStatus("Shipped")).thenReturn(List.of(order));
        when(orderService.getPaginatedOrders(0, 10)).thenReturn(new PageImpl<>(List.of(order)));
        when(orderService.getPaginatedOrdersByCustomer(103, 0, 10)).thenReturn(new PageImpl<>(List.of(order)));
        when(orderService.getPaginatedOrdersByStatus("Shipped", 0, 10)).thenReturn(new PageImpl<>(List.of(order)));
        when(orderService.createOrder(any())).thenReturn(order);
        when(orderService.updateOrder(eq(10100), any())).thenReturn(order);

        when(orderDetailsService.getAllOrderDetails()).thenReturn(List.of(details));
        when(orderDetailsService.getDetailsByOrderNumber(10100)).thenReturn(List.of(details));
        when(orderDetailsService.getOrderTotal(10100)).thenReturn(new BigDecimal("10223.83"));
        when(orderDetailsService.createOrderWithItems(any())).thenReturn(List.of(details));
        when(orderDetailsService.updateOrderItems(eq(10100), anyList())).thenReturn(List.of(details));

        when(productService.getAllProducts(any(Pageable.class))).thenReturn(new PageImpl<>(List.of(product)));
        when(productService.getProductsByProductLine(anyString(), any(Pageable.class))).thenReturn(new PageImpl<>(List.of(product)));
        when(productService.getProductByCode("S10_1678")).thenReturn(productDetails);
        when(productService.createProduct(any())).thenReturn(productDetails);
        when(productService.updateProduct(eq("S10_1678"), any())).thenReturn(productDetails);

        when(productLineService.getAllProductLines()).thenReturn(List.of(productLine));

        // Verify OPTIONS preflight + GET for all read endpoints
        String[] getEndpoints = {
                "/api/customers",
                "/api/customers/search?customerName=Atelier",
                "/api/customers/search/103",
                "/api/customers/count",
                "/api/customers/range?from=100&to=200",
                "/api/v1/employees/get-all",
                "/api/v1/employees/1002",
                "/api/v1/employees/managers",
                "/api/offices",
                "/api/offices/1",
                "/api/offices/1/employees",
                "/api/orders",
                "/api/orders/10100",
                "/api/orders/customer/103",
                "/api/orders/status/Shipped",
                "/api/orders/paginated",
                "/api/orders/customer/103/paginated",
                "/api/orders/status/Shipped/paginated",
                "/api/orders/details",
                "/api/orders/10100/details",
                "/api/orders/10100/total",
                "/api/v1/products",
                "/api/v1/products/by-line/Classic%20Cars",
                "/api/v1/products/S10_1678",
                "/api/v1/product-lines"
        };

        for (String endpoint : getEndpoints) {
            mockMvc.perform(options(endpoint)
                            .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                            .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "GET"))
                    .andExpect(status().isOk())
                    .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

            mockMvc.perform(get(endpoint)
                            .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN))
                    .andExpect(status().isOk())
                    .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));
        }

        // Verify POST /api/v1/employees/add (emp create) with CORS preflight and actual request
        String empJson = """
                {
                  "firstName": "John",
                  "lastName": "Doe",
                  "extension": "x999",
                  "email": "john.doe@classicmodelcars.com",
                  "jobTitle": "Sales Rep",
                  "officeCode": "1",
                  "managerNumber": 1002
                }
                """;
        mockMvc.perform(options("/api/v1/employees/add")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "POST")
                        .header(HttpHeaders.ACCESS_CONTROL_REQUEST_HEADERS, "Content-Type"))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        mockMvc.perform(post("/api/v1/employees/add")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(empJson))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN))
                .andExpect(jsonPath("$.employeeNumber").value(1002));

        // Verify PUT /api/v1/employees/{id}
        mockMvc.perform(put("/api/v1/employees/1002")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(empJson))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        // Verify POST & PUT for Customers, Offices, Orders, OrderDetails, Products
        String customerJson = """
                {
                  "customerNumber": 501,
                  "customerName": "Test Customer",
                  "contactLastName": "Doe",
                  "contactFirstName": "Jane",
                  "phone": "1234567890",
                  "addressLine1": "123 Main St",
                  "city": "NYC",
                  "country": "USA"
                }
                """;
        mockMvc.perform(post("/api/customers")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(customerJson))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        mockMvc.perform(put("/api/customers/103")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(customerJson))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        String officeJson = """
                {
                  "officeCode": "8",
                  "city": "Pune",
                  "phone": "+91 20 123456",
                  "addressLine1": "MG Road",
                  "country": "India",
                  "postalCode": "411001",
                  "territory": "APAC"
                }
                """;
        mockMvc.perform(post("/api/offices")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(officeJson))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        mockMvc.perform(put("/api/offices/1")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(officeJson))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        String orderJson = """
                {
                  "orderNumber": 10500,
                  "orderDate": "2026-12-08",
                  "requiredDate": "2026-12-15",
                  "status": "In Process",
                  "customerNumber": 103
                }
                """;
        mockMvc.perform(post("/api/orders")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderJson))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        mockMvc.perform(put("/api/orders/10100")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderJson))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        String orderWithItemsJson = """
                {
                  "orderNumber": 10501,
                  "customerNumber": 103,
                  "orderDate": "2026-12-08",
                  "requiredDate": "2026-12-15",
                  "status": "In Process",
                  "items": [
                    { "productCode": "S10_1678", "quantityOrdered": 2, "priceEach": 95.70 }
                  ]
                }
                """;
        mockMvc.perform(post("/api/orders/with-items")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderWithItemsJson))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        String orderItemsJson = """
                [
                  { "productCode": "S10_1678", "quantityOrdered": 3, "priceEach": 95.70 }
                ]
                """;
        mockMvc.perform(put("/api/orders/10100/items")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderItemsJson))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        String productJson = """
                {
                  "productCode": "S99_9999",
                  "productName": "Test Car",
                  "productLine": "Classic Cars",
                  "productScale": "1:18",
                  "productVendor": "Autoart",
                  "productDescription": "Test description",
                  "quantityInStock": 10,
                  "buyPrice": 50.00,
                  "msrp": 100.00
                }
                """;
        mockMvc.perform(post("/api/v1/products")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(productJson))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));

        mockMvc.perform(put("/api/v1/products/S10_1678")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(productJson))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN));
    }

    @Test
    void corsBehaviorMatchesCorsConfigAndProductControllerAnnotation() throws Exception {
        // Global CorsConfig allows only http://localhost:8080, so 8081 is rejected on other controllers
        mockMvc.perform(get("/api/v1/employees/get-all")
                        .header(HttpHeaders.ORIGIN, OTHER_ORIGIN))
                .andExpect(status().isForbidden())
                .andExpect(header().doesNotExist(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN));

        mockMvc.perform(get("/api/customers")
                        .header(HttpHeaders.ORIGIN, OTHER_ORIGIN))
                .andExpect(status().isForbidden())
                .andExpect(header().doesNotExist(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN));

        // ProductController also has @CrossOrigin(origins = "http://localhost:8081"), so 8081 still passes there
        mockMvc.perform(get("/api/v1/products")
                        .header(HttpHeaders.ORIGIN, OTHER_ORIGIN))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, OTHER_ORIGIN));
    }

    @Test
    void corsHeadersPreservedOnEmployeeCreateErrors() throws Exception {
        String invalidEmpJson = """
                {
                  "firstName": "",
                  "lastName": "Doe",
                  "extension": "x999",
                  "email": "not-an-email",
                  "jobTitle": "Sales Rep",
                  "officeCode": "1"
                }
                """;
        mockMvc.perform(post("/api/v1/employees/add")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidEmpJson))
                .andExpect(status().isBadRequest())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN))
                .andExpect(jsonPath("$.status").value(400));

        when(employeeService.addEmployee(any()))
                .thenThrow(new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists"));

        String validEmpJson = """
                {
                  "firstName": "John",
                  "lastName": "Doe",
                  "extension": "x999",
                  "email": "dup@classicmodelcars.com",
                  "jobTitle": "Sales Rep",
                  "officeCode": "1"
                }
                """;
        mockMvc.perform(post("/api/v1/employees/add")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validEmpJson))
                .andExpect(status().isConflict())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN))
                .andExpect(jsonPath("$.message").value("Email already exists"));
    }

    @Test
    void getEmployeesByOfficeReturnsEmployeeListAndHandlesNotFound() throws Exception {
        EmployeeResponseDTO emp = new EmployeeResponseDTO();
        emp.setEmployeeNumber(1002);
        emp.setFirstName("Diane");
        emp.setLastName("Murphy");
        emp.setOfficeCity("San Francisco");

        when(officeService.getEmployeesByOfficeCode("1")).thenReturn(List.of(emp));
        when(officeService.getEmployeesByOfficeCode("999"))
                .thenThrow(new OfficeNotFoundException("Office not found with code: 999"));

        mockMvc.perform(get("/api/offices/1/employees")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN))
                .andExpect(jsonPath("$[0].employeeNumber").value(1002))
                .andExpect(jsonPath("$[0].firstName").value("Diane"))
                .andExpect(jsonPath("$[0].addressLine1").doesNotExist());

        mockMvc.perform(get("/api/offices/999/employees")
                        .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN))
                .andExpect(status().isNotFound())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, ALLOWED_ORIGIN))
                .andExpect(jsonPath("$.message").value("Office not found with code: 999"));
    }
}
