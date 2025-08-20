package com.think.ecom.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.think.ecom.response.ResponseDto;
import com.think.ecom.response.ResponseMetadata;
import com.think.ecom.response.ValidationError;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseDto<Void>> handleResourceNotFound(
            ResourceNotFoundException ex, HttpServletRequest request) {
        
        log.warn("Resource not found: {} for request: {}", ex.getMessage(), request.getRequestURI());
        
        ResponseDto<Void> response = ResponseDto.<Void>builder()
                .status("error")
                .message(ex.getMessage())
                .metadata(ResponseMetadata.current())
                .build();
                
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseDto<Void>> handleValidation(
            MethodArgumentNotValidException ex) {
        
        List<ValidationError> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> ValidationError.builder()
                        .field(error.getField())
                        .code("INVALID_VALUE")
                        .message(error.getDefaultMessage())
                        .rejectedValue(error.getRejectedValue())
                        .build())
                .toList();
        
        ResponseDto<Void> response = ResponseDto.error("Validation failed", errors);
        return ResponseEntity.badRequest().body(response);
    }
    
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResponseDto<Void>> handleConstraintViolation(
            ConstraintViolationException ex) {
        
        List<ValidationError> errors = ex.getConstraintViolations()
                .stream()
                .map(violation -> ValidationError.builder()
                        .field(violation.getPropertyPath().toString())
                        .code("CONSTRAINT_VIOLATION")
                        .message(violation.getMessage())
                        .rejectedValue(violation.getInvalidValue())
                        .build())
                .toList();
        
        ResponseDto<Void> response = ResponseDto.error("Constraint violation", errors);
        return ResponseEntity.badRequest().body(response);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseDto<Void>> handleGeneral(
            Exception ex, HttpServletRequest request) {
        
        log.error("Unexpected error occurred for request: {}", request.getRequestURI(), ex);
        
        ResponseDto<Void> response = ResponseDto.<Void>builder()
                .status("error")
                .message("An unexpected error occurred. Please contact support.")
                .metadata(ResponseMetadata.current())
                .build();
                
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    
}