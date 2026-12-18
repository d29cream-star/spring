package com.kh.study.human.model.dao;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.kh.study.human.model.dto.HumanDto;

@Mapper
public interface HumanMapper {

	@Insert("INSERT INTO TB_HUMAN VALUES(#{humanNo}, #{humanName}, #{HumanAge}, 'N')")
	public void save(HumanDto dto);

	@Select("SELECT HUMAN_NO, HUMAN_NAME, HUMAN_AGE FROM TB_HUMAN WHERE STATUS = 'N' ORDER BY HUMAN_NO DESC")
	public List<HumanDto> selectHumanList();

	@Select("SELECT HUMAN_NO, HUMAN_NAME, HUMAN_AGE FROM TB_HUMAN WHERE STATUS = 'N' AND HUMAN_NO = #{humanNo} ")
	Optional<HumanDto> selectHuman(Long humanNo);
	//public HumanDto selectHuman(Long humanNo);

	@Update("UPDATE TB_HUMAN SET STATUS = 'Y' WHERE HUMAN_NO = #{humanNo}")
	int delete(Long humanNo);

	@Update("UPDATE TB_HUMAN SET HUMAN_NAME = #{humanName}, HUMAN_AGE = #{humanAge} WHERE HUMAN_NO = #{humanNo}")
	int update(Long humanNo, String humanName, int humanAge);
	
	
	
}
