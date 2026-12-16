package com.kh.study.api.model.vo;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Value;

@Value
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

	private final Integer code;
	private final String message;
	private final T data;
	
	
	public static <T> ApiResponse<T> success(T data){
		return new ApiResponse<>(200, "요청에 성공했습니다.", data);
	}
	public static <T> ApiResponse<T> success(){
		return new ApiResponse<>(200, "요청에 성공했습니다.", null);	
	}
	public static <T> ApiResponse<T> created(T data){
		return new ApiResponse<>(201, "요청에 성공했습니다.", data);	
	}
	public static <T> ApiResponse<T> noContent(){
		return new ApiResponse<>(204, "요청에 성공했습니다.", null);	
	}
	public static <T> ApiResponse<T> badRequest(T data){
		return new ApiResponse<>(400, "유효하지 않은 요청입니다.", data);	
	}
	public static <T> ApiResponse<T> notFound(){
		return new ApiResponse<>(404, "잘못된 요청입니다.", null);	
	}
	public static <T> ApiResponse<T> notFound(String msg){
		return new ApiResponse<>(404, msg, null);	
	}
}
