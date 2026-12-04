package com.kh.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.kh.spring.model.dto.MemberDto;
import com.kh.spring.model.service.MemberService;

@Controller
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
	public String login(MemberDto member) {
	//	System.out.printf("id : %s, pwd : %s", member.getMemberId(), member.getMemberPwd());
	
		memberService.login(member);
		
		return "main";
	}
	
}
