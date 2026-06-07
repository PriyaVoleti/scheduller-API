package com.aproject.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aproject.springboot.entity.Subjects;
import com.aproject.springboot.service.SubjectService;

@RestController
@RequestMapping("/subject")
public class SubjectController {

	@Autowired
	private SubjectService subjectService;
	
	@PostMapping("/insertSubject")
	public void insertSubject(@RequestBody Subjects sub) {
		subjectService.insertSubject(sub);
	}
	
	@GetMapping("/getSubject")
	public List<Subjects> getSubjects(){
		return subjectService.getSubjects();
	}
}
