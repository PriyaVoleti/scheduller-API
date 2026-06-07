package com.aproject.springboot.service;


import com.aproject.springboot.dto.UserSubjectDto;
import com.aproject.springboot.repository.UserSubjectRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class UserSubjectService implements UserSubjectServiceDeclarations{

	@Autowired
	private UserSubjectRepository userSubjectDao;
	
	public String insertUserSubject(UserSubjectDto userSubjectDto) {
		System.out.println(userSubjectDto);
		try {
		userSubjectDao.insertIntoUserSubject(userSubjectDto.getSubjectId(),userSubjectDto.getUserId());
		}
		catch(Exception e) {
			return "user is present";
		}
		return "Data successfully inserted";
	}

}
