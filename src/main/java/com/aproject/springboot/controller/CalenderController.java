package com.aproject.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aproject.springboot.dto.AvailabilitiesDto;
import com.aproject.springboot.service.AvailabilitiesService;

@RestController
@RequestMapping("/calender")
public class CalenderController {
	
	@Autowired
	private AvailabilitiesService availabilitiesService;
		
	@PostMapping("/insertCalender")
	public void insertCalender(@RequestBody AvailabilitiesDto a) {
		System.out.println(a);
		availabilitiesService.insertCalender(a);
	}
	
	@GetMapping("/getCalender")
	public List<AvailabilitiesDto> getCalender(){
		return availabilitiesService.getAllCalenders();
	}
	
}
