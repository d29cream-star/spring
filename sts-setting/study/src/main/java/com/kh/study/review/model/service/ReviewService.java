package com.kh.study.review.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.study.review.model.dao.ReviewMapper;
import com.kh.study.review.model.vo.Review;
import com.kh.study.review.model.vo.ReviewRequest;
import com.kh.study.review.model.vo.ReviewResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewService {

	private final ReviewMapper reviewMapper;

	public void insertReview(Long ucSeq, ReviewRequest rr) {
		/*
		if(ucSeq < 0){
			throw new NegativeSeqException("음수일 수 없어요.");
		}
		
		Review r = Review.builder().reviewContent(rr.getReviewContent())
										.ucSeq(ucSeq)
										.build();
		*/
		
		reviewMapper.insertReview(Review.create(ucSeq, rr.getReviewContent()));
	}
	public List<ReviewResponse> selectReviewList(Long ucSeq){
		/*
		List<Review> reviews =  reviewMapper.selectReviewList(ucSeq);
		
		List<ReviewResponse> reviewResponses = new ArrayList();

		for(int i = 0; i < reviews.size(); i++) {
		Review r = reviews.get(0);
		ReviewResponse rr = ReviewResponse.from(r);
		reviewResponses.add(rr);
		}
		return reviewResponses;
		*/
		return reviewMapper.selectReviewList(ucSeq)
							.stream()
							.map(review -> ReviewResponse.from(review))
							.toList();
	}
	
	
}
