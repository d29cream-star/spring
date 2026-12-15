package com.kh.practice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.practice.api.ApiResponse;
import com.kh.practice.model.dto.CafeDto;
import com.kh.practice.model.service.CafeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cafe")
@RequiredArgsConstructor
public class CafeController {

	private final CafeService cafeService;
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<CafeDto>>> selectList(){
		List<CafeDto> list = cafeService.selectList();
		return ResponseEntity.ok(ApiResponse.success());
	}
	@PostMapping
	public ResponseEntity<ApiResponse<CafeDto>> insert(@Valid CafeDto cafe){
		cafeService.insert(cafe);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(null));
	}
	@GetMapping("/{no}")
	public ResponseEntity<ApiResponse<CafeDto>> select(@PathVariable("no") int menuId){
		CafeDto cafe = cafeService.select(menuId);
		return ResponseEntity.ok(ApiResponse.success());
	}
	@PatchMapping("/{no}")
	public ResponseEntity<Void> update(@PathVariable("no") int menuId){
		cafeService.update(menuId);
		return ResponseEntity.ok().build(); 
	}
	@DeleteMapping("/{no}")
	public ResponseEntity<Void> delete(@PathVariable("no") int menuId){
		cafeService.delete(menuId);
		return ResponseEntity.noContent().build();
	}
}
