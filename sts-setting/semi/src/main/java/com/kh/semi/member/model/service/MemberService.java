package com.kh.semi.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.semi.exception.DuplicateIdException;
import com.kh.semi.exception.FailInsertMemberException;
import com.kh.semi.member.model.dao.MemberMapper;
import com.kh.semi.member.model.vo.Member;
import com.kh.semi.member.modle.dto.MemberDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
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
}
