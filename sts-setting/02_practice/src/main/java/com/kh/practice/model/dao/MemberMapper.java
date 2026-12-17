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

	@Select("SELECT MEMBER_ID, MEMBER_PWD, MEMBER_NAME, EMAIL FROM TB_MEMBER ORDER BY MEMBER_ID")
	List<MemberDto> selectList();

	@Insert("INSERT INTO TB_MEMBER VALUES (MEMBER_ID = #{memberId}, MEMBER_PWD = #{memberPwd},"
			+ "MEMBER_NAME = #{memberName}, EMAIL #{email})")
	void insert(MemberDto member);

	@Select("SELECT MEMBER_ID, MEMBER_PWD, MEMBER_NAME, EMAIL FROM TB_MEMBER WHERE MEMBER_ID = #{memberId} AND STATUS = 'N'")
	MemberDto select(MemberDto member);

	@Update("UPDATE TB_MEMBER SET MEMBER_PWD = #{memberPwd} WHERE MEMBER_ID = #{memberId} WHERE STATUS = 'N'")
	int update(String memberId);

	@Delete("UPDATE TB_MEMBER SET STATUS = 'Y' WHERE MEMBER_ID =#{memberId} AND STATUS = 'N' ")
	int delete(String memberId);


}
