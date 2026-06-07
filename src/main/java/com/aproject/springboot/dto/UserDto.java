package com.aproject.springboot.dto;

public class UserDto {

	private Long uId;

	private String userName;

	public UserDto(Long uId, String userName) {
		super();
		this.uId = uId;
		this.userName = userName;
	}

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

	@Override
	public String toString() {
		return "UserDto [uId=" + uId + ", userName=" + userName + "]";
	}

}
