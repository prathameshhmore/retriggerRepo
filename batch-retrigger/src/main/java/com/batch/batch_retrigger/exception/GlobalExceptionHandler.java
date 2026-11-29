package com.batch.batch_retrigger.exception;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	// Global Exception Handling
	
		// Validation errors
	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<String> handleValidationException(MethodArgumentNotValidException ex) {

	        String error = ex.getBindingResult().getFieldError().getDefaultMessage();

	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request: " + error);
	    }
	    
	    // File not found / IO issues
	    @ExceptionHandler(java.io.IOException.class)
	    public ResponseEntity<String> handleIOException(IOException ex) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("File processing error: " + ex.getMessage());
	    }

	    // Generic fallback
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<String> handleGenericException(Exception ex) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error occurred");
	    }
}
