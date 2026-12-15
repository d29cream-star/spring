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
	public void update(PracticeDto practice) {
		int result = practiceMapper.update(practice);
		if(result < 1 ) {
			throw new ItemNotFoundException("존재하지 않는 아이템입니다.");
		}
	}
	public void delete(Long itemNo) {
		int result = practiceMapper.delete(itemNo);
		if(result < 1) {
			throw new ItemNotFoundException("존재하지 않는 아이템입니다.");
		}
	}

}
