package com.kh.trip.model.service;

import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TripService {

	public String getTrips(int pageNo) {
		StringBuilder sb = new StringBuilder();
		sb.append("https://apis.data.go.kr/3330000/HeaundaeTourAttrInfoService/getTourAttrList");
		sb.append("?serviceKey=7a12219702092b5e5e683f235fa3e94a9f91313c1b4d55f479bf629b7a4b8799");
		sb.append("&pageNo" + pageNo);
		sb.append("&numOfRows=5");
		sb.append("&resultType=json");
		
		URI uri = null;
		try {
			uri = new URI(sb.toString());
		}catch(URISyntaxException e) {
			e.printStackTrace();
		}
		String res = new RestTemplate().getForObject(uri, String.class);
		return res;
	}

	public String getTrip(String trrsrtNm) {
		StringBuilder sb = new StringBuilder();
		sb.append("https://apis.data.go.kr/3330000/HeaundaeTourAttrInfoService/getTourAttrList");
		sb.append("?serviceKey=7a12219702092b5e5e683f235fa3e94a9f91313c1b4d55f479bf629b7a4b8799");
		sb.append("&pageNo=1");
		sb.append("&numOfRows=5");
		sb.append("&resultType=json");
		sb.append("trrsrtNm=" + trrsrtNm);
		
		URI uri = null;
		try {
			uri = new URI(sb.toString());
		}catch(URISyntaxException e) {
			e.printStackTrace();
		}
		String res = new RestTemplate().getForObject(uri, String.class);
		return res;
	}

		

}
