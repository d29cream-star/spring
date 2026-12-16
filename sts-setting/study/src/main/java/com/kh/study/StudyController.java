package com.kh.study;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name="공부용 api", description="영세 작성해보기")
@CrossOrigin("*")
@Slf4j
@RestController
@RequestMapping("study")
@RequiredArgsConstructor
public class StudyController {

	private final Study study;
	
	@Operation(summary="응답테스트", description="키밸류로 전환")
	@ApiResponses({
		@ApiResponse(responseCode="200", description="응답반환 성공"),
		@ApiResponse(responseCode="404", description="존재 안함")
	})
	@GetMapping
	public Map<String, String> test(){
		return Map.of("result", "요청 성공");
		}
} 
