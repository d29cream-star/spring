package com.kh.study.review.model.vo;

import java.time.LocalDateTime;

import com.kh.study.exception.NegativeSeqException;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

	private Long reviewNo;
	private Long ucSeq;
	private String reviewContent;
	private LocalDateTime createDate;
	
	public static Review create(Long ucSeq, String reviewContent) {
		if(ucSeq == null || ucSeq < 0){
			throw new NegativeSeqException("맛집 번호가 올바르지 않습니다.");
		}
		return Review.builder()
					 .ucSeq(ucSeq)
					 .reviewContent(reviewContent)
					 .build();
	}
	
	
	
	
}
