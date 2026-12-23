package com.kh.semi.auth.model.service;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.semi.auth.model.dto.LoginRequestDto;
import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.exception.CustomAuthenticationException;
import com.kh.semi.member.model.dto.LoginResponseDto;
import com.kh.semi.token.model.service.TokenService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class AuthService {

	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;
	
	public LoginResponseDto login(LoginRequestDto lrd) {
		
		Authentication auth = null;
		try {
		auth = authenticationManager.authenticate(
							 new UsernamePasswordAuthenticationToken(lrd.getMemberId(),lrd.getMemberPwd()) //인증신청서
		);
	
		}catch(AuthenticationException e) {
			e.printStackTrace();
			throw new CustomAuthenticationException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}
		
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();//인증된 정보 꺼내기
		log.info("로그인에 성공한 회원의 아이디 : {}, 이름 : {}", user.getUsername(), user.getMemberName());
	
		Map<String, String> tokens = tokenService.getTokens(user);
	
		return LoginResponseDto.builder()
				               .memberId(user.getUsername())
				               .memberName(user.getMemberName())
				               .role(user.getAuthorities().iterator().next().getAuthority())
				               .accessToken(tokens.get("accessToken"))
				               .refreshToken(tokens.get("refreshToken"))
				               .build();
	}

	
}
