package com.kh.trip.model.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trip {

	private int reviewNo;
	@NotBlank(message="관광지명을 입력해주세요.")
	private String trrsrtNm;
	@NotBlank(message="닉네임을 입력해주세요.")
	private String nickName;
	@NotBlank(message="내용을 입력해주세요.")
	private String reviewContent;
	private LocalDateTime createDate;
	
	
}
