package com.api.ecommerce.models;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="carts")
public class CartEntity {
	
	@Id	
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(optional=false,fetch = FetchType.LAZY)
	@JoinColumn(name="user_id",nullable=false,unique=true)
	@OnDelete(action=OnDeleteAction.CASCADE)
	private UserEntity user;
	
	@OneToMany(mappedBy="cart",cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private List<CartProductsEntity> cartProducts;
	
	@CreationTimestamp
    @Column(updatable = false,name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

	public CartEntity() {
		super();
	}

	public CartEntity(UserEntity user) {
		super();
		this.user = user;
		this.cartProducts = Collections.emptyList();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UserEntity getUser() {
		return user;
	}

	public void setUser(UserEntity user) {
		this.user = user;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public List<CartProductsEntity> getCartProducts() {
		return cartProducts;
	}

	public void setCartProducts(List<CartProductsEntity> cartProducts) {
		this.cartProducts = cartProducts;
	}
    
}
