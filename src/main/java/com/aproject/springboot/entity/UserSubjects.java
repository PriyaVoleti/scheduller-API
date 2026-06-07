package com.aproject.springboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="userSubject")
public class UserSubjects {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userSubjectId;
	
	@OneToOne
	@JoinColumn(name="userId")
	private Users userId;
	
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="subjectId")
	private Subjects subjectId;

	public Long getUserSubjectId() {
		return userSubjectId;
	}

	public void setUserSubjectId(Long userSubjectId) {
		this.userSubjectId = userSubjectId;
	}

	public Users getUserId() {
		return userId;
	}

	public void setUserId(Users userId) {
		this.userId = userId;
	}

	public Subjects getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(Subjects subjectId) {
		this.subjectId = subjectId;
	}
	
	
	@Override
	public String toString() {
		return "UserSubjects [userSubjectId=" + userSubjectId + ", userId=" + userId + ", subjectId=" + subjectId + "]";
	}

}
