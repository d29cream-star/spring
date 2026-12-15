package com.kh.practice.model.dao;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CafeMapper {

	@Select("SELECT ")
	void selectList();

}
