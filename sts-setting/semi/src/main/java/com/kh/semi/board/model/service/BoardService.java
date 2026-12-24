package com.kh.semi.board.model.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.board.model.dao.BoardMapper;
import com.kh.semi.board.model.dto.BoardRequestDto;
import com.kh.semi.board.model.dto.BoardResponseDto;
import com.kh.semi.board.model.vo.Board;
import com.kh.semi.board.model.vo.BoardSummary;
import com.kh.semi.file.FileService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class BoardService {

	private final BoardMapper boardMapper;
	private final FileService fileService;
	
	public void save(BoardRequestDto brd, MultipartFile file, CustomUserDetails user) {
		
		String filePath = fileService.store(file);

		/*
		Board board = Board.builder()
				           .boardTitle(brd.getBoardTitle())
				           .boardWriter(user.getUsername())
				           .boardContent(brd.getBoardContent())
				           .fileUrl(filePath)
				           .build();
		 */
		//Board board = Board.of(brd, user.getUsername(), storeIfPresent(file));
		boardMapper.save(Board.of(brd, user.getUsername(), storeIfPresent(file)));
		
	}
	private String storeIfPresent(MultipartFile file) {
		return file != null ? fileService.store(file):null;
	}
	public List<BoardSummary> findAll(int page) {
		//List<BoardSummary> boards = boardMapper.findAll(page*5,5);
		//log.info("{}", boards);
		
		
		return boardMapper.findAll(page*5,5);
	}
	public BoardResponseDto findByBoardNo(Long boardNo) {
		return BoardResponseDto.from(boardMapper.findByBoardNo(boardNo).orElseThrow(()-> new RuntimeException("잘못된 요청입니다.")));
	}
}
