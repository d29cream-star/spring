package com.kh.study.review.model.vo;

import java.time.format.DateTimeFormatter;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ReviewResponse {

	private Long reviewNo;
	private String reviewContent;
	private String createDate;
	


	public static ReviewResponse from(Review review) {
		return new ReviewResponse(review.getReviewNo(),
								  review.getReviewContent(),
								  review.getCreateDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
	}



}
