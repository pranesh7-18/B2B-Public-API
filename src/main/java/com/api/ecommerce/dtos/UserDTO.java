package com.api.ecommerce.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDTO {
		
	@NotBlank(message="name field is missing or blank")
	@Size(max=30,message="name must not exceed 30 characters")
	private String name;
	
	@NotBlank(message="username field is missing or blank")
	private String username;
	
	@NotBlank(message="username field is missing or blank")
	private String password;
	
	@NotBlank(message="email field is missing or blank")
	private String email;
	
	@NotBlank(message = "phone field is missing or blank")
	@Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be exactly 10 digits")
	private String phone;

	
	
	public UserDTO() {
		super();
	}

	public UserDTO(String name, String username, String password, String email, String phone) {
		super();
		this.name = name;
		this.username = username;
		this.password = password;
		this.email = email;
		this.phone = phone;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
}
