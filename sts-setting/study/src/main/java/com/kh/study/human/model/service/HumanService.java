package com.kh.study.human.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.study.exception.HumanNotFoundException;
import com.kh.study.human.model.dao.HumanMapper;
import com.kh.study.human.model.dto.HumanDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HumanService {

	private final HumanMapper humanMapper;

	public void insertHuman(HumanDto human) {
		/*if(human.getHumanName().trim().length() == 0) {
			throw new BadHumanNameException("유효하지 않은 이름입니다.");
		}*/
	
		humanMapper.save(human);

	}

	public List<HumanDto> selectHumanList() {
		return humanMapper.selectHumanList();
	}

	public HumanDto selectHuman(Long humanNo) {
/*
		HumanDto human = humanMapper.selectHuman(humanNo);
		if(human == null) {
			throw new HumanNotFoundException("존재하지 않는 회원입니다.");
		}
		
		return human;*/
	
		return humanMapper.selectHuman(humanNo)
				          .orElseThrow(() -> new HumanNotFoundException("존재하지 않는 회원입니다."));
	}

	public void update(Long humanNo,String humanName, int humanAge) {
		int result = humanMapper.update(humanNo, humanName, humanAge);
		if(result < 1) {
			throw new HumanNotFoundException("존재하지 않는 회원입니다.");
		}
	}

	public void delete(Long humanNo) {
		int result = humanMapper.delete(humanNo);
		if(result < 1) {
			throw new HumanNotFoundException("존재하지 않는 회원입니다.");
		}
			
	 	
	}
		
}
