package com.aproject.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aproject.springboot.dto.UserSubjectDto;
import com.aproject.springboot.service.UserSubjectService;

@RestController
@RequestMapping("/userSubjects")
public class UserSubjectController {

	@Autowired
	private UserSubjectService userSubjectService;
	
	@PostMapping("/insertUserSubject")
	public String userSubjectService(@RequestBody UserSubjectDto uSubDto) {
		return userSubjectService.insertUserSubject(uSubDto);
	}
}
