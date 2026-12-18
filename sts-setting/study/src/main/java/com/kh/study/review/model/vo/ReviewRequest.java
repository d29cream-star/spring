package com.kh.study.review.model.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ReviewRequest {

	@NotBlank(message="리뷰 내용은 필수 입니다.")
	@Size(max= 166, message="리뷰는 166자까지 작성 가능합니다.")
	private String reviewContent;
}
