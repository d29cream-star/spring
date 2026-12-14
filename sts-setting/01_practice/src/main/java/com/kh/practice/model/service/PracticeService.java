package com.kh.practice.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.practice.exception.ItemNotFoundException;
import com.kh.practice.model.dao.PracticeMapper;
import com.kh.practice.model.dto.PracticeDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PracticeService {

	private final PracticeMapper practiceMapper; 
	
	public List<PracticeDto> selectList() {
		return practiceMapper.selectList();
	}
	public void insert(PracticeDto practice) {
		practiceMapper.insert(practice);
	}
	public PracticeDto select(Long itemNo) {
		return practiceMapper.select(itemNo).orElseThrow(()-> new ItemNotFoundException("아이템이 없습니다"));
	}
	public void update(Long itemNo) {
		practiceMapper.update(itemNo);
	}
	public void delete(Long itemNo) {
		practiceMapper.delete(itemNo);
	}

}
