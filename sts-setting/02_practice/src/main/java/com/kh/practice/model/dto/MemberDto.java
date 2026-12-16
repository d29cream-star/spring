package com.kh.practice.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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

	@NotBlank(message="필수 입력값입니다.")
	@Pattern(regexp="^\\w{5,12}&")
	private String memberId;
	@NotBlank(message="필수 입력값입니다.")
	private String memberPwd;
	@NotBlank(message="필수 입력값입니다.")
	private String memberName;
	@NotBlank(message="필수 입력값입니다.")
	@Email
	private String email;
	private String enrollDate;
	private String status;
	
}
