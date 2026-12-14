package com.kh.practice.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PracticeDto {
	
	@Positive(message="양수여야 합니다.")
	@NotNull(message="필수 작성 요소 입니다.")
	private Long ItemNo;
	@NotBlank(message="필수 작성 요소 입니다.")
	private String ItemName;
	@NotBlank(message="필수 작성 요소 입니다.")
	private String ItemLocation;
	@NotNull(message="필수 작성 요소 입니다.")
	@Min(value=1, message="1 이상이여야합니다.")
	private int ItemQuantity;
	private String returned;
}
