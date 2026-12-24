package com.kh.semi.member.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
	public class Member {
	private String memberId;
	private String memberPwd;
	private String memberName;
	private String role;
	private String statue;
	private Date createDate;
	
	public static Member create(String memberId, String hashedPwd, String memberName) {
		return Member.builder()
	                 .memberId(memberId)
	                 .memberPwd(hashedPwd)
	                 .memberName(memberName)
	                 .role("ROLE_USER")
	                 .build();
		
	}
	
}
