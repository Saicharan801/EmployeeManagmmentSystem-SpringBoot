package com.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobleExceptionHandler {
	
	@ExceptionHandler(exception=ProductNotFoundException.class)
	public ResponseEntity<ErrorMessage> ExceptionHandler(ProductNotFoundException ex){
		ErrorMessage message=new ErrorMessage(ex.getMessage(),new Date(),HttpStatus.NOT_FOUND.toString());
		return new ResponseEntity<>(message,HttpStatus.NOT_FOUND);
	}

}
