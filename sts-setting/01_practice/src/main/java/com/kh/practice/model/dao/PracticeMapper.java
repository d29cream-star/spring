package com.kh.practice.model.dao;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.kh.practice.model.dto.PracticeDto;

@Mapper
public interface PracticeMapper {

	@Select("SELECT ITEM_NO, ITEM_NAME, ITEM_LOCATION, ITEM_QUANTITY, RETURNED FROM TB_ITEM ORDER BY ITEM_NO DESC") 
	List<PracticeDto> selectList();
	
	@Insert("INSERT INTO TB_ITEM VALUES (ITEM_NO = #{itemNo}, ITEM_NAME = #{itemName}, ITEM_LOCATION = #{itemLocation}, ITEM_QUANTITY = #{itemQuantity}, RETURNED = 'N')")
	void insert(PracticeDto practice);

	@Select("SELECT ITEM_NO, ITEM_NAME, ITEM_LOCATION, ITEM_QUANTITY, RETURNED FROM TB_ITEM WHERE ITEM_NO = #{itemNo}")
	//PracticeDto select(Long itemNo);
	Optional<PracticeDto> select(Long itemNo);
	
	@Update("UPDATE TB_ITEM SET ITEM_NAME = #{itemName}, ITEM_QUANTITY = #{itemQuantity} WHERE ITEM_NO = #{itemNo}")
	int update(PracticeDto practice);

	@Update("UPDATE TB_ITEM SET RETURNED = 'Y' WHERE ITEM_NO = #{itemNo}")
	int delete(Long itemNo);
	

}
