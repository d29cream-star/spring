package com.kh.study.human.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HumanDto {

	@NotNull(message = "필수 작성 요소입니다.")
	private Long humanNo;
	@NotBlank(message = "이름은 필수 작성 요소 입니다.")
	private String humanName;
	@NotNull(message="필수 작성 요소입니다.")
	@Min(value=1, message="1이상이어야 합니다.")
	private int humanAge;
	private String status;
}
