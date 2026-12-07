package com.kh.spring.member.model.service;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.kh.spring.member.model.dao.MemberDao;
import com.kh.spring.member.model.dao.MemberMapper;
import com.kh.spring.member.model.dto.MemberDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {

	private final SqlSessionTemplate sqlSession;
	private final MemberDao memberDao;
	private final BCryptPasswordEncoder passwordEncoder;
	private final MemberMapper memberMapper;
	
	/*
	@Autowired
	public MemberService(SqlSessionTemplate sqlSession, MemberDao memberDao) {
		this.sqlSession = sqlSession;
		this.memberDao = memberDao;
	}*/
	
	public MemberDto login(MemberDto member) {
		//return memberDao.login(sqlSession, member);
		MemberDto loginMember = memberMapper.login(member);
		if(loginMember == null) {
			throw new RuntimeException("아이디 또는 비밀번호가 틀림");
		}
		if(passwordEncoder.matches(member.getMemberPwd(), loginMember.getMemberPwd())) {
			return loginMember;
		}
		
		return null;
	}
	public void signUp(MemberDto member) {
		//System.out.println("평문 :" + member.getMemberPwd());
		//System.out.println("암호문 :" + passwordEncoder.encode(member.getMemberPwd()));
		//log.info("평문 : {}", member.getMemberPwd());
		//log.info("암호문 : {}", passwordEncoder.encode(member.getMemberPwd()));
		
		member.setMemberPwd(passwordEncoder.encode(member.getMemberPwd()));
		//memberDao.signUp(sqlSession, member);
		memberMapper.signUp(member);
	}

}
