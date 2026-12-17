package com.kh.study.food.model.service;

import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FoodService {

	public String getFoods(int pageNo) {
		StringBuilder sb = new StringBuilder();
		sb.append("https://apis.data.go.kr/6260000/FoodService/getFoodKr");
		sb.append("?serviceKey=7a12219702092b5e5e683f235fa3e94a9f91313c1b4d55f479bf629b7a4b8799");
		sb.append("&numOfRows=10");
		sb.append("&resultType=json");
		sb.append("&pageNo=" + pageNo);

		URI uri = null;
		try {
			uri = new URI(sb.toString());

		} catch (URISyntaxException e) {
			e.printStackTrace();
		}
		String res = new RestTemplate().getForObject(uri, String.class); // RestClient , WebClient=>리액티브 (논블로킹)
		log.info("맛집응답 : {}", res);
		return res;
	}

	public String getFood(int id) {

		StringBuilder sb = new StringBuilder();
		sb.append("https://apis.data.go.kr/6260000/FoodService/getFoodKr");
		sb.append("?serviceKey=7a12219702092b5e5e683f235fa3e94a9f91313c1b4d55f479bf629b7a4b8799");
		sb.append("&numOfRows=10");
		sb.append("&resultType=json");
		sb.append("&pageNo=1");
		sb.append("&UC_SEQ=" + id);

		URI uri = null;
		try {
			uri = new URI(sb.toString());

		} catch (URISyntaxException e) {
			e.printStackTrace();
		}
		String res = new RestTemplate().getForObject(uri, String.class); // RestClient , WebClient=>리액티브 (논블로킹)
		log.info("맛집응답 : {}", res);
		
		return res;

	}

}
