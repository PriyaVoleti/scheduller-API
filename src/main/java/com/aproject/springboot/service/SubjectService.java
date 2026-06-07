package com.aproject.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aproject.springboot.entity.Subjects;
import com.aproject.springboot.repository.SubjectRepository;

@Service
public class SubjectService {
	
	
	@Autowired
	private SubjectRepository subjectDao;
	
	public void insertSubject(Subjects sub) {
		subjectDao.save(sub);
	}
	
	public List<Subjects> getSubjects(){
		return subjectDao.findAll();
	}
	
}
