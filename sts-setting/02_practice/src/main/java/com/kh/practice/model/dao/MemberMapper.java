package com.kh.practice.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.kh.practice.model.dto.MemberDto;

@Mapper
public interface MemberMapper {

	@Select("")
	List<MemberDto> selectList();

	@Insert("")
	void insert(MemberDto member);

	@Select("")
	MemberDto select(String keyword);

	@Update("")
	int update(String memberId);

	@Delete("")
	int delete(String memberId);


}
