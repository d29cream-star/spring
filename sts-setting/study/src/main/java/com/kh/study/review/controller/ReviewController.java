package com.kh.study.review.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.study.review.model.service.ReviewService;
import com.kh.study.review.model.vo.ReviewRequest;
import com.kh.study.review.model.vo.ReviewResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@CrossOrigin("*")
@RequestMapping("/foods/{ucSeq}/reviews")
@RestController
@RequiredArgsConstructor
public class ReviewController {

	private final ReviewService reviewService;
	
	@PostMapping
	public ResponseEntity<Void> insertReview(@Valid @RequestBody ReviewRequest rr, 
											@PathVariable ("ucSeq") Long ucSeq){
		reviewService.insertReview(ucSeq, rr);
		return ResponseEntity.status(HttpStatus.CREATED).body(null);
	}
	@GetMapping
	public List<ReviewResponse> selectReviewList(@PathVariable("ucSeq") Long ucSeq){
		return reviewService.selectReviewList(ucSeq);
	}
}
