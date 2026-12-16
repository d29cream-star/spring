package com.kh.spring.member.model.service;

import java.security.InvalidParameterException;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.kh.spring.exception.MemberIdFormatException;
import com.kh.spring.member.model.dto.MemberDto;

@Component
public class MemberValidator {
	
	private static final Pattern ID_PATTERN = Pattern.compile("^\\w{5,12}$"); // 현업 스타일
	
	public void validatedMember(MemberDto member) {
		ID_PATTERN.matcher(member.getMemberId()).matches();
		checkNull(member);
		checkBlank(member);
		checkIdFormat(member);
	}
	
	private void checkNull(MemberDto member) {
		if(member == null) {
			throw new RuntimeException("잠시 후 다시 시도해 주세요.");
		}
	}

	private void checkBlank(MemberDto member) {
		if(member.getMemberId() == null || member.getMemberId().trim().isEmpty()) {
			throw new InvalidParameterException("유효하지 않은 아이디 입니다.");
			
		}
	} 
	private void checkIdFormat(MemberDto member) {
		if(!member.getMemberId().matches("^\\w{5,12}$")) {
			throw new MemberIdFormatException("아이디는 영문, 숫자, _ 조합, 5~12 자 여야 합니다.");
		}
	}
	
}
