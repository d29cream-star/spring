package com.kh.practice.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.practice.model.vo.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<?> MemberNotFoundException(BusinessException e) {
		return ResponseEntity.badRequest().body(ApiResponse.notFound());
	}
}
