package com.DTO;

import jakarta.persistence.Column;

public class UserDto {
	@Column(unique = true)
	String username;
	String password;
	public UserDto() {
		super();
	}
	public UserDto(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
