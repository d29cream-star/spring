package com.kh.practice.model.vo;

import org.jspecify.annotations.Nullable;

import lombok.RequiredArgsConstructor;
import lombok.Value;

@Value
@RequiredArgsConstructor
public class ApiResponse<T> {
	
	private final int code;
	private final String message;
	private final T data;
		
	public static <T> ApiResponse<T> success(){
		return new ApiResponse<>(200, "성공", null);
	}
	public static <T> ApiResponse<T> created(T data){
		return new ApiResponse<>(201, "성공", data);
	}
	
	public static <T> ApiResponse<T> notFound() {
		return new ApiResponse<>(400, "유효하지 않은 요청입니다.", null);
	}
	public static <T> ApiResponse<T> noContent(){
		return new ApiResponse<>(404, "조회된 결과가 없습니다.", null);
				
	}

}
