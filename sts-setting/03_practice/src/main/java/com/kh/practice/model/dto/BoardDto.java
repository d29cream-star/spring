package com.kh.practice.model.dto;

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
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BoardDto {

	@Positive(message="양수만 입력가능합니다.")
	@NotNull(message="필수 입력값입니다.")
	private Long boardId;
	private String memberId;
	@NotBlank(message="필수 입력값입니다.")
	private String boardTitle;
	@NotBlank(message="필수 입력값입니다.")
	private String boardContent;
	private int count;
	private String createDate;
	private String Status;
}
