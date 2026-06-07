package com.aproject.springboot.dto;

public class UserSubjectDto {
	
	private Long userId;
	
	private Long subjectId;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(Long subjectId) {
		this.subjectId = subjectId;
	}

	@Override
	public String toString() {
		return "UserSubjectDto [userId=" + userId + ", subjectId=" + subjectId + "]";
	}

	
	
	
}
