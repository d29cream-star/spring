package com.kh.practice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.practice.model.dto.BoardDto;
import com.kh.practice.model.service.BoardService;
import com.kh.practice.model.vo.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/boards")
@CrossOrigin("*")
@RequiredArgsConstructor
public class BoardController {

	private final BoardService boardService;
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<BoardDto>>> selectList(){
		List<BoardDto> boards = boardService.selectList();
		return ResponseEntity.ok(ApiResponse.success(boards));
	}
	@PostMapping
	public ResponseEntity<?> insert(@Valid BoardDto board){
		boardService.insert(board);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(null));
		
	}
	@GetMapping("{/no}")
	public ResponseEntity<ApiResponse<BoardDto>> select(@PathVariable("no") Long boardId){
		BoardDto board = boardService.select(boardId);
		return ResponseEntity.ok(ApiResponse.success(null));
	}
	@PatchMapping("{/no}")
	public ResponseEntity<Void> update(@PathVariable("no") BoardDto board){
		boardService.update(board);
		return ResponseEntity.ok().build();
	}
	@DeleteMapping("{/no}")
	public ResponseEntity<Void> delete(@PathVariable("no") Long boardId){
		boardService.delete(boardId);
		return ResponseEntity.noContent().build();
	}
}
