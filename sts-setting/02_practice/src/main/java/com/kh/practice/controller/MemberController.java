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

import com.kh.practice.model.dto.MemberDto;
import com.kh.practice.model.service.MemberService;
import com.kh.practice.model.vo.ApiResponse;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {

	private final MemberService memberService;
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<MemberDto>>> selectList(){
		memberService.selectList();
		return ResponseEntity.ok(ApiResponse.success());
	}
	@PostMapping
	public ResponseEntity<ApiResponse<MemberDto>> insert(@Valid MemberDto member){
		memberService.insert(member);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(null));
	}
	@GetMapping("/{no}")
	public ResponseEntity<ApiResponse<MemberDto>> select(@PathVariable("no") HttpSession session, String keyword){
		MemberDto loginMember= (MemberDto)memberService.select(memberId);
		session.setAttribute(loginMember);
		return ResponseEntity.ok(ApiResponse.success());
	}
	@PatchMapping("/{no}")
	public ResponseEntity<Void> update(@PathVariable("no") String memberId){
		memberService.update(memberId);
		return ResponseEntity.ok(ApiResponse.success());
	}
	@DeleteMapping("/{no}")
	public ResponseEntity<Void> delete(@PathVariable("no") String memberId)	{
		memberService.delete(memberId);
		return ResponseEntity.noContent().body(ApiResponse.noContent());
	}

	
}
