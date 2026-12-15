package com.kh.practice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.practice.model.dto.CafeDto;
import com.kh.practice.model.service.CafeService;

import io.swagger.v3.oas.models.responses.ApiResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class CafeController {

	private final CafeService cafeService;
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<CafeDto>>> selectList(){
		cafeService.select();
		return ResponseEntity.ok(ApiResponse.success());
	}
}
