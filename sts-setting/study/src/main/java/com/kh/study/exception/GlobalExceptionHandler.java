package com.kh.study.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.study.api.model.vo.ApiResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidation(MethodArgumentNotValidException e){
		//List<FieldError> err = e.getBindingResult().getFieldErrors();
		//log.info("{}", err);
		//for(int i = 0; i< err.size(); i++) {
		//	log.info("필드명 {}, 메세지 {}", err.get(i).getField(), err.get(i).getDefaultMessage());
		//}
		Map<String, String> error = new HashMap();
		
		//for(int i = 0; i < err.size(); i++) {
		//	error.put(err.get(i).getField(), err.get(i).getDefaultMessage());
		//}
		e.getBindingResult().getFieldErrors().forEach(err -> error.put(err.getField(), err.getDefaultMessage()));
		ApiResponse ar = new ApiResponse(400, "유효하지 않은 요청입니다", error);
		return ResponseEntity.badRequest().body(ar);
	}
	
	
	@ExceptionHandler(BadHumanNameException.class)
	public ResponseEntity<?> HandleBadName(BadHumanNameException e) {
		Map<String, String> error = Map.of("status", "400",
										   "msg", e.getMessage());
		
		ApiResponse ar = new ApiResponse(400, e.getMessage(), null);
		return ResponseEntity.badRequest().body(ar);
	}
	@ExceptionHandler(HumanNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handleNotFound(HumanNotFoundException e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				             .body(ApiResponse.notFound(e.getMessage()));
	}
	@ExceptionHandler(NegativeSeqException.class)
	public ResponseEntity<ApiResponse<Void>> handleNegativeSeq(NegativeSeqException e){
		return ResponseEntity.badRequest().body(new ApiResponse<>(400, e.getMessage(), null));
	}
}
