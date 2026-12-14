package com.kh.practice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.practice.model.dto.PracticeDto;
import com.kh.practice.model.vo.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ApiResponse<PracticeDto>> ItemNotFoundException(BusinessException e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.notFound());
	}
	
}
