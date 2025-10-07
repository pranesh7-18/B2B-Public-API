package com.api.ecommerce.dtos;

import java.util.List;

public class VendorDTO {
	private Long id;
	private Long userId;
	private String company;
	List<ResponseProductDTO> products;
	
	public VendorDTO() {
		super();
	}
	
	public VendorDTO(Long id, Long userId, String company, List<ResponseProductDTO> products) {
		super();
		this.id = id;
		this.userId = userId;
		this.company = company;
		this.products = products;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public List<ResponseProductDTO> getProducts() {
		return products;
	}

	public void setProducts(List<ResponseProductDTO> products) {
		this.products = products;
	}

}
