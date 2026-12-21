package com.kh.semi.auth.model.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.semi.auth.model.dto.LoginRequestDto;
import com.kh.semi.auth.model.vo.CustomUserDetails;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class AuthService {

	private final AuthenticationManager authenticationManager;
	
	public void login(LoginRequestDto lrd) {
	
		
		Authentication auth = 
		authenticationManager.authenticate(
							 new UsernamePasswordAuthenticationToken(lrd.getMemberId(),lrd.getMemberPwd()) //인증신청서
							 );
		
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		
	}

	
}
