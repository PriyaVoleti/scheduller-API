package com.aproject.springboot.service;

import java.util.List;

import com.aproject.springboot.entity.Subjects;

public interface SubjectServiceDeclarations {
	
	public void insertSubject(Subjects sub);
	public List<Subjects> getSubjects();

}
