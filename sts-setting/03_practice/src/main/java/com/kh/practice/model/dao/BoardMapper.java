package com.kh.practice.model.dao;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.kh.practice.model.dto.BoardDto;

@Mapper
public interface BoardMapper {

	@Select("")
	public List<BoardDto> selectList();

	@Insert("")
	public void insert(BoardDto board);

	@Select("")
	Optional<BoardDto> select(Long boardId);

	@Update("")
	public int update(BoardDto board);

	@Update("")
	public int delete(Long boardId);

}
