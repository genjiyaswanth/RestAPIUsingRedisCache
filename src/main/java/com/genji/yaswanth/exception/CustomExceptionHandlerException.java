package com.genji.yaswanth.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.genji.yaswanth.model.ErrorData;

@RestControllerAdvice
public class CustomExceptionHandlerException {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ErrorData> HandleEmployeeNotFoundException(EmployeeNotFoundException enfx){
		ErrorData error = new ErrorData(enfx.getMessage()
				,HttpStatus.NOT_FOUND.value()
				, new Date().toString()
				,"Employee");
		return new ResponseEntity<ErrorData>(error,HttpStatus.NOT_FOUND);
	}
}
