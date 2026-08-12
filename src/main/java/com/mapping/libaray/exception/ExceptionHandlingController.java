package com.mapping.libaray.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlingController {
	
	@ExceptionHandler(DuplicateNameIsNotAllow.class)
	public ResponseEntity<?> duplicateUserNameIsFound(DuplicateNameIsNotAllow duplicateNameIsNotAllow){
		
		ExceptionHandling exceptionHandling = new ExceptionHandling(
				duplicateNameIsNotAllow.getMessage(),
				duplicateNameIsNotAllow.getCause(),
				HttpStatus.NOT_EXTENDED
				);
		
		return new ResponseEntity<Object>(exceptionHandling, HttpStatus.BAD_REQUEST);
	}
	
	
	@ExceptionHandler(DataIsNotFound.class)
	public ResponseEntity<?> dataIsNotFoundException(DataIsNotFound dataIsNotFound){
		ExceptionHandling handling = new ExceptionHandling(
				dataIsNotFound.getMessage(),
				dataIsNotFound.getCause(),
				HttpStatus.NOT_FOUND
				);
		
		
		return new ResponseEntity<Object>(handling, HttpStatus.NOT_FOUND);
				
	}

}
