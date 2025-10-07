package com.api.ecommerce.security;

public class CurrentUserInformation {

	private final String username;
	private final Long id;
	private final String role;
	public CurrentUserInformation(String username, Long id, String role) {
		super();
		this.username = username;
		this.id = id;
		this.role = role;
	}
	public String getUsername() {
		return username;
	}
	public Long getId() {
		return id;
	}
	public String getRole() {
		return role;
	}

}
