package com.api.ecommerce.dtos;

public class RequestVendorDTO {
	private String company;

	
	public RequestVendorDTO() {
		super();
	}

	public RequestVendorDTO(String company) {
		super();
		this.company = company;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}
	
	
}
