package com.kh.trip.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TripResponse {

	private String nickName;
	private String reviewContent;
	private String createDate;
}
