package com.aproject.springboot.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class Users {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="userId")
	private Long uId;
	
	@Column(name="username",length=30,nullable=false)
	private String userName;
	
	@Column(length=30,unique=true,nullable=false)
	private String email;
	
	@Column(name="password",nullable=false)
	private String password;
		
	@OneToOne(mappedBy="userId",cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY)
	@JsonIgnore
	private UserSubjects uSub;
	
	@OneToMany(mappedBy="attendingUserId",fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Slots> slot;

	public Long getuId() {
		return uId;
	}

	public void setuId(Long uId) {
		this.uId = uId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserSubjects getuSub() {
		return uSub;
	}

	public void setuSub(UserSubjects uSub) {
		this.uSub = uSub;
	}

	public List<Slots> getSlot() {
		return slot;
	}

	public void setSlot(List<Slots> slot) {
		this.slot = slot;
	}

	@Override
	public String toString() {
		return "Users [uId=" + uId + ", userName=" + userName + ", email=" + email + ", password=" + password
				+ ", host=" + ", uSub=" + uSub + ", slot=" + slot + "]";
	}
	

	
}
