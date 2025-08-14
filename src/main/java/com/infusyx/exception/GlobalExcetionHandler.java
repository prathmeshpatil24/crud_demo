package com.infusyx.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExcetionHandler {
	
	
	
	@ExceptionHandler(InvalidInputExcetion.class)
	public ResponseEntity<?>handleInvalidInputExcetion(InvalidInputExcetion ex){
		
		Map<String, Object> response = new HashMap<>();
		response.put("timestamp", LocalDateTime.now());
		response.put("status", HttpStatus.BAD_REQUEST.value());
		response.put("error", "Bad Request");
		response.put("message", ex.getMessage());

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);	
	}
	
	
	  @ExceptionHandler(InvalidPaginationParameterException.class)
	    public ResponseEntity<?> handleInvalidPagination(InvalidPaginationParameterException ex) {
		  
		  Map<String, Object> response = new HashMap<>();
			response.put("timestamp", LocalDateTime.now());
			response.put("status", HttpStatus.BAD_REQUEST.value());
			response.put("error", "Bad Request");
			response.put("message", ex.getMessage());
			
	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }
	
	

}
