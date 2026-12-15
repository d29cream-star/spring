package com.kh.practice.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.kh.practice.model.dto.CafeDto;

@Mapper
public interface CafeMapper {

	@Select("SELECT MENU_ID, NAME, PRICE, CATEGORY, SOLD_OUT FROM TB_CAFE ORDER BY MENU_ID")
	List<CafeDto> selectList();
	
	@Insert("INSERT INTO TB_CAFE VALUES (MENU_ID =#{menuId}, NAME = #{name}, PRICE = #{price}, CATEGORY = #{category}, 'N' )")
	void insert(CafeDto cafe);

	@Select("SELECT MENU_ID, NAME, PRICE, CATEGORY, SOLD_OUT FROM TB_CAFE WHERE MENU_IN = #{menuId}")
	CafeDto select(int menuId);

	@Update("UPDATE TB_CAFE SET NAME = #{name}, PRICE = #{price} WHERE MENU_ID = #{menuId}")
	int update(int menuId);

	@Delete("UPDATE TB_CAFE SET SOLD_OUT = 'Y' WHERE MENU_ID = #{menuId}")
	int delete(int menuId);
	
	
	
	}
