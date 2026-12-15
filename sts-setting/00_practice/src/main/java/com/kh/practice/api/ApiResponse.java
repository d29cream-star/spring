package com.kh.practice.api;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Value;

@Value
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

	private final Integer code;
	private final String message;
	private final T data;
	
	public static <T> ApiResponse<T> success(){
		return new ApiResponse<>(200, "성공", null);
	}
	public static <T> ApiResponse<T> created(T data){
		return new ApiResponse<>(201,"성공", data);
	}
	public static <T> ApiResponse<T> noMenu(){
		return new ApiResponse<>(400, "실패", null);
	}
}
