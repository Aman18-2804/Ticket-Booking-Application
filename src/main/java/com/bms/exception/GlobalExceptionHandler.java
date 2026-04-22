package com.bms.exception;
import com.bms.dto.ApiResponse;
import org.springframework.http.*;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> notFound(ResourceNotFoundException e) {
        return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
    }
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<?>> badReq(BadRequestException e) {
        return ResponseEntity.status(400).body(ApiResponse.error(e.getMessage()));
    }
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<?>> badCreds(BadCredentialsException e) {
        return ResponseEntity.status(401).body(ApiResponse.error("Invalid email or password"));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> validation(MethodArgumentNotValidException e) {
        Map<String,String> errs = new LinkedHashMap<>();
        for (FieldError fe : e.getBindingResult().getFieldErrors()) errs.put(fe.getField(), fe.getDefaultMessage());
        return ResponseEntity.status(400).body(new ApiResponse<>(false,"Validation failed",errs));
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> general(Exception e) {
        return ResponseEntity.status(500).body(ApiResponse.error("Server error: " + e.getMessage()));
    }
}
