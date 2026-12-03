package com.classicbusinessmodel.classicbusinessmodel.exception;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.dao.DataIntegrityViolationException;

@RestControllerAdvice
public class GlobalExceptionHandlerEmp {

    // 404 - Resource not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            ResourceNotFoundException ex, HttpServletRequest request) {

        return ResponseEntity.status(404).body(
                new ErrorResponse(404, ex.getMessage(), request.getRequestURI())
        );
    }

    // 400 - Validation error
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex, HttpServletRequest request) {

        String message = ex.getBindingResult()
                .getFieldErrors().get(0).getDefaultMessage();

        return ResponseEntity.status(400).body(
                new ErrorResponse(400, message, request.getRequestURI())
        );
    }

    // 400 - Invalid JSON
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleInvalidJson(
            HttpMessageNotReadableException ex, HttpServletRequest request) {

        return ResponseEntity.status(400).body(
                new ErrorResponse(400, "Invalid JSON request", request.getRequestURI())
        );
    }

    // 409 - Database error
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseError(
            DataIntegrityViolationException ex, HttpServletRequest request) {

        return ResponseEntity.status(409).body(
                new ErrorResponse(409, "Duplicate data or database constraint violation",
                        request.getRequestURI())
        );
    }

    // 500 - Server error
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleOtherErrors(
            Exception ex, HttpServletRequest request) {

        return ResponseEntity.status(500).body(
                new ErrorResponse(500, "Something went wrong. Please try again later.",
                        request.getRequestURI())
        );
    }
}
