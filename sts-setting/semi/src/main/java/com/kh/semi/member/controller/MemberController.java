package com.kh.semi.member.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.dto.PasswordDto;
import com.kh.semi.member.model.dto.UpdatePasswordDto;
import com.kh.semi.member.model.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@CrossOrigin("*")
@RequestMapping("/api/members")
public class MemberController {

	private final MemberService memberService;

	@PostMapping
	public ResponseEntity<Void> insertMember(@Valid @RequestBody MemberDto member){
		memberService.insertMember(member);
		return ResponseEntity.status(201).build();
	}
	@GetMapping("/me") 
	public ResponseEntity<?> me(@AuthenticationPrincipal CustomUserDetails user){
		
		//Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		//CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();  이 두줄이 @로 바꿀 수 있음
		//log.info("user: {}", user);
		//return ResponseEntity.ok(Map.of("me", "me"));
		return ResponseEntity.ok(Map.of("memberId", user.getUsername(),
										"memberName", user.getMemberName(),
										"role", user.getAuthorities().iterator().next().getAuthority()));
				
	}
	@PatchMapping
	public ResponseEntity<Void> changePassword(@Valid @RequestBody UpdatePasswordDto upd,
											   @AuthenticationPrincipal CustomUserDetails user){
		
		
		memberService.changePassword(user, upd);
		
		return ResponseEntity.ok().build();
	}
	@DeleteMapping
	public ResponseEntity<Void> deleteByPassword(@AuthenticationPrincipal CustomUserDetails user,
												 @Valid @RequestBody PasswordDto password){
		memberService.deleteByPassword(user, password.getPassword());
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	

}
