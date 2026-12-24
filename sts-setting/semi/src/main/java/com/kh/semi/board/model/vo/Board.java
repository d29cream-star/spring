package com.kh.semi.board.model.vo;

import java.time.LocalDateTime;

import com.kh.semi.board.model.dto.BoardRequestDto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Board {

	private Long boardNo;
	private String boardTitle;
	private String boardWriter;
	private String boardContent;
	private String fileUrl;
	private LocalDateTime createDate;
	private String status;
	
	public static Board of(BoardRequestDto board, String writer, String fileUrl) {
		return Board.builder()
				    .boardTitle(board.getBoardTitle().trim())
				    .boardContent(board.getBoardContent())
				    .boardWriter(writer)
				    .fileUrl(fileUrl)
				    .build();
	}
}
