package com.kh.trip.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class TripRequest {
	
	@NotBlank(message="필수 입력입니다.")
	private String nickName;
	@NotBlank(message="내용을 입력해주세요.")
	@Size(max=100, message="최대 자까지 작성가능합니다.")
	private String reviewContent;

	
}
