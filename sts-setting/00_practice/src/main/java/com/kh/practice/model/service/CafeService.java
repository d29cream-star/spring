package com.kh.practice.model.service;

import org.springframework.stereotype.Service;

import com.kh.practice.model.dao.CafeMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CafeService {

	private final CafeMapper cafeMapper;
	
	public void select() {
		cafeMapper.selectList();
	}

}
