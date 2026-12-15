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

import com.kh.practice.model.dto.PracticeDto;
import com.kh.practice.model.service.PracticeService;
import com.kh.practice.model.vo.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/practice")
@RequiredArgsConstructor
public class PracticeController {

	private PracticeService practiceService;
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<PracticeDto>>> selectList(){
		List<PracticeDto> list = practiceService.selectList();
		return ResponseEntity.ok(ApiResponse.success());
	}
	@PostMapping
	public ResponseEntity<ApiResponse<PracticeDto>> insert(@Valid PracticeDto practice){
		practiceService.insert(practice);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(null));
	}
	@GetMapping("/{no}")
	public ResponseEntity<ApiResponse<PracticeDto>> select(@PathVariable("no") Long itemNo){
		PracticeDto practice = practiceService.select(itemNo);
		return ResponseEntity.ok(ApiResponse.success());
	}
	@PatchMapping("/{no}")
	public ResponseEntity<Void> update(@PathVariable("no") PracticeDto practice){
		practiceService.update(practice);
		return ResponseEntity.ok().build();
	}
	@DeleteMapping("/{no}")
	public ResponseEntity<Void> delete(@PathVariable("no") Long itemNo){
		practiceService.delete(itemNo);
		return ResponseEntity.noContent().build();
	}
}
