package com.kh.practice.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.practice.exception.MenuNotFoundException;
import com.kh.practice.model.dao.CafeMapper;
import com.kh.practice.model.dto.CafeDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CafeService {

	private final CafeMapper cafeMapper;
	
	public List<CafeDto> selectList() {
		List<CafeDto> list = cafeMapper.selectList();
		return list;
	
	}

	public void insert(CafeDto cafe) {
		cafeMapper.insert(cafe);
	}

	public CafeDto select(int menuId) {
		CafeDto cafe = cafeMapper.select(menuId);
		return cafe;
	}

	public void update(int menuId) {
		int result = cafeMapper.update(menuId);
		if(result < 1) {
			throw new MenuNotFoundException("메뉴 없음");
		}
	}

	public void delete(int menuId) {
		int result = cafeMapper.delete(menuId);
		if(result < 1) {
			throw new MenuNotFoundException("메뉴 없음");
		}
	}
	
	

}
