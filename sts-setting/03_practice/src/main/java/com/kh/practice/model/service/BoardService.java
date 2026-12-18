package com.kh.practice.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.practice.exception.BoardNotFoundException;
import com.kh.practice.model.dao.BoardMapper;
import com.kh.practice.model.dto.BoardDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {

	private final BoardMapper boardMapper;

	public List<BoardDto> selectList() {
		return boardMapper.selectList();
	}

	public void insert(BoardDto board) {
		boardMapper.insert(board);
	}

	public BoardDto select(Long boardId) {
		return boardMapper.select(boardId)
						  .orElseThrow(() -> new BoardNotFoundException("존재하지 않는 게시글입니다."));
	}

	public int update(BoardDto board) {
		int result = boardMapper.update(board);
		if(result < 1) {
			new BoardNotFoundException("존재하지 않는 게시글입니다");
		}
		return result;
	}

	public int delete(Long boardId) {
		int result = boardMapper.delete(boardId);
		if(result < 1) {
			new BoardNotFoundException("존재하지 않는 게시글입니다");
		}
		return result;
	}

}
