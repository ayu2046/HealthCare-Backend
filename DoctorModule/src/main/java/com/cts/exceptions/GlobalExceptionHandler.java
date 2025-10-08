package com.cts.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
<<<<<<< HEAD
public class GlobalExceptionHandler  {
	
	@ExceptionHandler(DoctorNotFoundException.class)
	public ResponseEntity<String> handleEmployeeNotFoundException(DoctorNotFoundException px){
		return new ResponseEntity<String>(px.getMessage(), HttpStatus.NOT_FOUND);
	}
 
=======
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {
        return new ResponseEntity<>("Internal Server Error: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
>>>>>>> 88000052c8b6eeb5fb28b03636594b7c1c5e2280
}
