package com.cts.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler  {
	
	@ExceptionHandler(DoctorNotFoundException.class)
	public ResponseEntity<String> handleEmployeeNotFoundException(DoctorNotFoundException px){
		return new ResponseEntity<String>(px.getMessage(), HttpStatus.NOT_FOUND);
	}
 
}
