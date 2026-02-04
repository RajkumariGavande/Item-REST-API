package com.cjc.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

	@RestControllerAdvice
	public class GlobalExceptionHandler {

	    // Handle resource not found
	    @ExceptionHandler(ResourceNotFoundException.class)
	    public ResponseEntity<?> handleResourceNotFound(ResourceNotFoundException ex) {
	        Map<String, Object> response = new HashMap<>();
	        response.put("error", ex.getMessage());
	        response.put("status", HttpStatus.NOT_FOUND.value());
	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }

	    // Handle validation errors
	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException ex) {
	        Map<String, String> errors = new HashMap<>();

	        ex.getBindingResult().getFieldErrors()
	                .forEach(error ->
	                        errors.put(error.getField(), error.getDefaultMessage()));

	        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	    }

	    // Generic exception
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<?> handleGenericException(Exception ex) {
	        Map<String, Object> response = new HashMap<>();
	        response.put("error", "Internal Server Error");
	        response.put("details", ex.getMessage());
	        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}


