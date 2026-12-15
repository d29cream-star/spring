package com.kh.practice.model.dto;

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
public class CafeDto {

	private int menuId;
	private String name;
	private int price;
	private String category;
	private String soldOut;
}