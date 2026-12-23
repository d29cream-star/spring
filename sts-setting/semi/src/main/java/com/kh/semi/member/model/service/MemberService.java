package com.kh.semi.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.exception.CustomAuthenticationException;
import com.kh.semi.exception.DuplicateIdException;
import com.kh.semi.exception.FailInsertMemberException;
import com.kh.semi.member.model.dao.MemberMapper;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.dto.UpdatePasswordDto;
import com.kh.semi.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {

	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	
	public void insertMember(MemberDto member) {
		int count = memberMapper.countByMemberId(member.getMemberId());
		if(count > 0) {
			throw new DuplicateIdException("중복된 아이디 입니다.");
		}
		Member m = Member.create(member.getMemberId(),
								 passwordEncoder.encode(member.getMemberPwd()),
								 member.getMemberName());

		int result = memberMapper.insertMember(m);
		
		if(result < 1) {
			throw new FailInsertMemberException("예외!");
		}
		
	}
	@Transactional
	public void changePassword(CustomUserDetails user, UpdatePasswordDto upd) {
		String memberPwd = upd.getMemberPwd();
		String encodedPwd = user.getPassword();
		matchingPassword(memberPwd, encodedPwd);
		String newPassword = passwordEncoder.encode(upd.getUpdatePwd());
		
		memberMapper.changePassword(user.getUsername(), newPassword);
	}
	@Transactional
	public void deleteByPassword(CustomUserDetails user, String password) {
		matchingPassword(password,user.getPassword());
		memberMapper.deleteByPassword(user.getUsername());
		
		
	}
	
	private void matchingPassword(String rawPassword, String encodedPassword) {
		if(!passwordEncoder.matches(rawPassword, encodedPassword)) {
			throw new CustomAuthenticationException("비밀번호가 일치하지 않습니다.");
		}
		
	}
}
