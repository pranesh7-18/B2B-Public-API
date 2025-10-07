package com.api.ecommerce.dtos;

import java.time.LocalDateTime;
import java.util.List;

public class CartDTO {
	
	private Long id;
	private Long userId;
	private List<ResponseProductDTO> produts;
	private Double totalPrice;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
	public CartDTO() {
		super();
	}
	
	public CartDTO(Long id, Long userId, List<ResponseProductDTO> produts, Double totalPrice, LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.userId = userId;
		this.produts = produts;
		this.totalPrice = totalPrice;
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
	public List<ResponseProductDTO> getProduts() {
		return produts;
	}
	public void setProduts(List<ResponseProductDTO> produts) {
		this.produts = produts;
	}
	public Double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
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
