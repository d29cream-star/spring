package com.kh.semi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.semi.exception.model.dto.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ErrorResponse> handleDublicateId(BusinessException e){
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
		
	}
	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ErrorResponse> handleFailInsertMember(BusinessException e){
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
		
	}
}
