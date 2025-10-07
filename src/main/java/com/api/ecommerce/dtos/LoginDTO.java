package com.api.ecommerce.dtos;

import jakarta.validation.constraints.NotBlank;

public class LoginDTO {
	
	@NotBlank(message="username must not be null or empty")
	private String username;
	@NotBlank(message="password must not be null or empty")
	private String password;
	
	public LoginDTO() {
		super();
	}
	public LoginDTO(String username, String password) {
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

