package com.kh.spring.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.kh.spring.board.model.dto.BoardDto;

@Controller
@RequestMapping(value="/r", produces="application/json; charset=UTF-8")
public class RevolutionController {

/*	
	@ResponseBody
	@GetMapping("/a")
	public BoardDto a() {
		BoardDto a =new BoardDto();
		a.setBoardTitle("1");
		return a;
	}*/
	
	@ResponseBody
	@GetMapping("/a")
	public ResponseEntity<BoardDto> a(){
		BoardDto a = new BoardDto();
		a.setBoardTitle("1");
		return ResponseEntity.ok(a);
	}
	
	
	
	
}
