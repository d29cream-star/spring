package com.kh.spring.member.model.service;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.kh.spring.exception.MemberIdNotFoundException;
import com.kh.spring.exception.PasswordNotMatchException;
import com.kh.spring.member.model.dao.MemberMapper;
import com.kh.spring.member.model.dto.MemberDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {

	//private final SqlSessionTemplate sqlSession;
	//private final MemberDao memberDao;
	private final PasswordEncoder passwordEncoder;
	private final MemberValidator memberValidator;
	private final MemberMapper memberMapper;
	
	/*:
	@Autowired
	public MemberService(SqlSessionTemplate sqlSession, MemberDao memberDao) {
		this.sqlSession = sqlSession;
		this.memberDao = memberDao;
	}*/
	
	public MemberDto login(MemberDto member) {
		//return memberDao.login(sqlSession, member);
		MemberDto loginMember = memberMapper.login(member);
		
		
		return validateLoginMember(loginMember, member.getMemberPwd());
		//return null;
		
	}
	
	private MemberDto validateLoginMember(MemberDto loginMember, String memberPwd) {
	
		findId(loginMember);
		return checkPwd(memberPwd, loginMember);
	
	}
	
	private void findId(MemberDto loginMember) {
		if(loginMember == null) {
			throw new MemberIdNotFoundException("아이디 또는 비밀번호가 틀림");
		
		}
		
	}
	private MemberDto checkPwd(String memberPwd, MemberDto loginMember) {
		if(passwordEncoder.matches(memberPwd, loginMember.getMemberPwd())) {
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
		memberValidator.validatedMember(member);
		//memberDao.signUp(sqlSession, member);
		memberMapper.signUp(member);
	}

	public void update(MemberDto member, HttpSession session) {
		MemberDto loginMember = ((MemberDto)session.getAttribute("loginMember"));
		member.setMemberId(loginMember.getMemberId());
		int result = memberMapper.update(member);
	
		if(result != 1) {
			throw new RuntimeException("정보 수정에 실패했습니다, 관리자에게 문의하세요.");
		}
		
		loginMember.setMemberName(member.getMemberName());
		loginMember.setEmail(member.getEmail());

	
	}

	public void delete(HttpSession session, String memberPwd) {
		
		MemberDto loginMember = (MemberDto)session.getAttribute("loginMember");
		if(loginMember == null) {
			throw new RuntimeException("로그인하세요");
		}
		if(!passwordEncoder.matches(memberPwd, loginMember.getMemberPwd())) {
			throw new PasswordNotMatchException("비밀번호가 일치하지 않습ㄴ디ㅏ.");
		}
		int result = memberMapper.delete(loginMember.getMemberId());
	
		if(result != 1) {
			throw new MemberIdNotFoundException("관리자에게 문의하세요");
		}
		session.removeAttribute("loginMember");
	}
}
