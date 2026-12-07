package com.kh.spring.member.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.spring.member.model.dto.MemberDto;

@Mapper
public interface MemberMapper {

	@Select("""
			SELECT
				  , MEMBER_ID
				  , MEMBER_PWD
				  , MEMBER_NAME
				  , EMAIL
				  , ENROLL_DATE
				  , STATUS
		      FROM
			     	TB_MEMBER
			 WHERE
			 		MEMBER_ID = #{memberId}
			""")	

	MemberDto login(MemberDto member);
		
	@Insert("INSERT INTO TB_MEMBER VALUES(#{memberId}, #{memberPwd}, #{memberName}, #{email}, SYSDATE, 'N'")
	void signUp(MemberDto member);	
	
}
