package com.kh.semi.comment.model.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.board.model.service.BoardService;
import com.kh.semi.comment.model.dao.CommentMapper;
import com.kh.semi.comment.model.dto.CommentRequestDto;
import com.kh.semi.comment.model.dto.CommentResponseDto;
import com.kh.semi.comment.model.vo.Comment;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommentService {

	private final CommentMapper commentMapper;
	private final BoardService boardService;
	
	public void save(CommentRequestDto crd, CustomUserDetails user) {
		//String commentWriter = user.getUsername();
		Long boardNo = crd.getRefBoardNo();
		boardService.findByBoardNo(boardNo);
		
		Comment comment = Comment.of(user.getUsername(), crd.getCommentContent(), boardNo);
		commentMapper.save(comment);
}

	public List<CommentResponseDto> findByRefBoardNo(Long boardNo) {
		boardService.findByBoardNo(boardNo);
		List<Comment> c = commentMapper.findByRefBoardNo(boardNo);
		/*
		List<CommentResponseDto> comments = new ArrayList();
		
		for(int i = 0; i < c.size(); i++) {
			CommentResponseDto crd = CommentResponseDto.from(c.get(i));
			comments.add(crd);
		}*/
		return commentMapper.findByRefBoardNo(boardNo)
				            .stream()
				            .map(CommentResponseDto::from)
				            .toList();
	}
}
