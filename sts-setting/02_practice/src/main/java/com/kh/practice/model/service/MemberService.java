package com.kh.practice.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.practice.exception.MemberNotFoundException;
import com.kh.practice.model.dao.MemberMapper;
import com.kh.practice.model.dto.MemberDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
	
	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	
	public List<MemberDto> selectList() {
		List<MemberDto> members = memberMapper.selectList();
		return members;
	}
	public void insert(MemberDto member) {
		passwordEncoder.encode(member.getMemberPwd());
		memberMapper.insert(member);
	}
	public MemberDto select(MemberDto member) {
		MemberDto loginMember = memberMapper.select(member);
		passwordEncoder.matches(member.getMemberPwd(), loginMember.getMemberPwd());
		return loginMember;
	}
	public void update(String memberId) {
		int result = memberMapper.update(memberId);
		if(result < 1 ) {
			throw new MemberNotFoundException("해당 회원이 존재하지 않습니다.");
		}
	}
	public void delete(String memberId) {
		int result = memberMapper.delete(memberId);
		if(result < 1) {
			throw new MemberNotFoundException("해당 회원이 존재하지 않습니다.");
		}
	}

}
