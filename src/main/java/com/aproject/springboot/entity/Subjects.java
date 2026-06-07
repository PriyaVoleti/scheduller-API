package com.aproject.springboot.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="subjects")
public class Subjects {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="subjectId")
	private Long subId;
	
	@Column(name="subject",unique=true,length=30,nullable=false)
	private String subject;
	
	
	@OneToMany(mappedBy="subjectId",cascade = CascadeType.ALL)
	@JsonIgnore
	private List<UserSubjects> uSubs;

	public Long getSubId() {
		return subId;
	}

	public void setSubId(Long subId) {
		this.subId = subId;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public List<UserSubjects> getuSubs() {
		return uSubs;
	}

	public void setuSubs(List<UserSubjects> uSubs) {
		this.uSubs = uSubs;
	}

	@Override
	public String toString() {
		return "Subjects [subId=" + subId + ", subject=" + subject + ", uSubs=" + uSubs + "]";
	}
	
}
