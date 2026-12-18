package com.kh.practice.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.kh.practice.model.vo.ApiResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ApiResponse<Void>> BoardNotFoundException(BusinessException e) {
		return ResponseEntity.badRequest().body(new ApiResponse<>(400,e.getMessage(), null ));
	}
	
}
