package com.kh.spring.member.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kh.spring.member.model.dto.MemberDto;
import com.kh.spring.member.model.service.MemberService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequiredArgsConstructor
public class MemberController {
	
	//@RequestMapping("login")
	//public void login() {
	//	System.out.println("로그인");
	//}
	/*
	@RequestMapping("login")
	public String login(HttpServletRequest request) {
		String id = request.getParameter("id");
		String pwd = request.getParameter("pwd");
		
		System.out.printf("id : %s, pwd : %s", id, pwd);
		return "main";
	}*/
	/*
	@RequestMapping("login")
	public String login(@RequestParam(value="id") String id,
						@RequestParam(value="pwd") String pwd) {
		
		System.out.printf("id : %s, pwd : %s", id, pwd);
		return "main";
	}*/
	/*
	@RequestMapping("login")
	public String login(String id, String pwd) {
		System.out.printf("id : %s, pwd : %s", id, pwd);
		MemberDto md = new MemberDto();
		md.setMemberId(id);
		md.setMemberPwd(pwd);
		return "main";
	}*/
	
	@Autowired
	private MemberService memberService;
	
	
	@RequestMapping("login")
	public String login(MemberDto member, HttpSession session) {
	//	System.out.printf("id : %s, pwd : %s", member.getMemberId(), member.getMemberPwd());
	
		MemberDto userInfo = memberService.login(member);
		
		if(userInfo != null) {
			session.setAttribute("loginMember", userInfo);
			//localhost:8000/spring/
			return "redirect:/";
			
		}else {
			session.setAttribute("msg","로그인에 실패했습니다.");
			return "include/error_page";
		}

	}
	
	/* 생성자 주입	
	private final MemberService memberService;
	
	@Autowired
	public MemberController(MemberService memberService) {
		this.memberService = memberService;
	}
	*/
	
	@GetMapping("join")
	public String join() {
		return "member/join";
	}
	
	@PostMapping("members")
	public String signUp(MemberDto member)	{
		//System.out.println(member);
		memberService.signUp(member);
		
		return "redirect:/";
	}
	
	@GetMapping("logout")
	public String logout(HttpSession session) {
		session.removeAttribute("loginMember");
		return "redirect:/";
	}
	
	@GetMapping("mypage")
	public String mypage() {
		return "member/mypage";
	}
	
	@PostMapping("edit")
	public String update(MemberDto member, HttpSession session) {
		memberService.update(member, session);
		return "redirect:mypage";
	}
	@PostMapping("delete")
	public String delete(@RequestParam(value="memberPwd") String memberPwd, HttpSession session) {
		memberService.delete(session, memberPwd);
		return "redirect:/";
	}

}
