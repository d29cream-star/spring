package com.kh.practice.member.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MemberDto {

	private String memberId;
	private String memberPwd;
	private String memberName;
	private String email;
	private String enrollDate;
	private String status;
}
