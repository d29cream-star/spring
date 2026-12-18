package com.kh.practice.model.vo;

import org.jspecify.annotations.Nullable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.kh.practice.model.dto.BoardDto;

import lombok.Value;

@Value
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

	private final int code;
	private final String message;
	private final T data;
	
	public static <T> ApiResponse<T> success(T data){
		return new ApiResponse<>(200,"성공", data);
	}

	public static <T> ApiResponse<T> created(T data) {
		return new ApiResponse<>(201, "성공", data);
	}
	
}
