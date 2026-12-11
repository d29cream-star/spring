package com.kh.spring.api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.kh.spring.api.service.MapleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("api/maple")
@RequiredArgsConstructor
public class MapleController {
	
	private final MapleService mapleService;

	@ResponseBody
	@GetMapping(produces="application/json; charset=UTF-8")
	public String findCharacter(@RequestParam(value="name") String name) {
		
		log.info("전달된 캐릭터명 : {}", name); 
		String res = mapleService.findId(name);
		log.info("메이플 api가 보내준 캐릭터 정보 : {}", res);
		return res;
	
	
	}
	@ResponseBody
	@GetMapping(value="/notice",produces="application/json; charset=UTF-8")
	public String findNotice() {
		return mapleService.findNotice();
	}
	
}
