package com.kh.spring.exception.controller;

import java.security.InvalidParameterException;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.kh.spring.exception.MemberIdNotFoundException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class ExceptionHandlingController {

	@ExceptionHandler(InvalidParameterException.class)
	public ModelAndView InvalidIdError(InvalidParameterException e) {
		//log.info("{}", e);
	//	ModelAndView mv = new ModelAndView();
		//mv.addObject("msg", e.getMessage()).setViewName("include/error_page");
		//return mv;
		return createErrorResponse(e);

	}
	//@ExceptionHandler({InvalidParameterException.class, MemberIdNotFoundExcption.class})
	private ModelAndView createErrorResponse(RuntimeException e) {
		log.info("발생 예외: {}, {} ", e, e.getMessage());
		ModelAndView mv = new ModelAndView();
		mv.addObject("msg", e.getMessage()).setViewName("include/error_page");
		return mv;
	}
	
	@ExceptionHandler(MemberIdNotFoundException.class)
	public ModelAndView idNotFoundError(MemberIdNotFoundException e) {
		/*log.info("발생 예외: {}, {} ", e, e.getMessage());
		ModelAndView mv = new ModelAndView();
		mv.addObject("msg", e.getMessage()).setViewName("include/error_page");
		return mv;*/
		return createErrorResponse(e);
	}

	
	/*
	@ExceptionHandler(BusinessException.class)
	public ModelAndView idNotFoundError(BusinessException e) {
		log.info("발생 예외: {}, {} ", e, e.getMessage());
		ModelAndView mv = new ModelAndView();
		mv.addObject("msg", e.getMessage()).setViewName("include/error_page");
		return mv; 
		return createErrorResponse(e); }
		
		 이렇게 쓰면 중복 해결!*/

	
	@ExceptionHandler(RuntimeException.class)
	public ModelAndView runtimeError(RuntimeException e) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("msg", "잠시 후 다시 시도해 주세요").setViewName("include/error_page");
		return mv;
	}
	
	
}
