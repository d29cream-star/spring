package com.kh.trip.model.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kh.trip.model.service.TripService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin("*")
@RequiredArgsConstructor
@RequestMapping("trips")
public class TripController {

	private final TripService tripService;
	
	@GetMapping
	public String getTrips(@RequestParam("pageNo") int PageNo) {
		return tripService.getTrips(PageNo);
	}
	@GetMapping
	public String getTrip(@PathVariable("trrsrtNm") String trrsrtNm){
		return tripService.getTrip(trrsrtNm);
	}
}
