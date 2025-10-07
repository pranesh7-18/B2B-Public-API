package com.api.ecommerce.dtos;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDTO {
	
	private Long id;
	private Long userId;
	private List<ResponseProductDTO> products;
	private String payment;
	private String status;
	private Double amount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

	public OrderDTO() {
		super();
	}
     
	public OrderDTO(Long id, Long userId, List<ResponseProductDTO> products, String payment, String status,
			Double amount, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.userId = userId;
		this.products = products;
		this.payment = payment;
		this.status = status;
		this.amount = amount;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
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

	public List<ResponseProductDTO> getProducts() {
		return products;
	}

	public void setProducts(List<ResponseProductDTO> products) {
		this.products = products;
	}

	public String getPayment() {
		return payment;
	}

	public void setPayment(String payment) {
		this.payment = payment;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

}
