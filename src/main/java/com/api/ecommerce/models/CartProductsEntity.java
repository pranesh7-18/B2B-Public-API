package com.api.ecommerce.models;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name="cart_products")
public class CartProductsEntity {
	
	@EmbeddedId
	private CartProductId id;
	
	@ManyToOne(fetch = FetchType.LAZY,optional=false)
    @MapsId("cartId")
	@JoinColumn(name = "cart_id",nullable=false)
	@OnDelete(action=OnDeleteAction.CASCADE)
    private CartEntity cart;

    @ManyToOne(fetch = FetchType.LAZY,optional=false)
    @MapsId("productId")
	@JoinColumn(name = "product_id",nullable=false)
	@OnDelete(action=OnDeleteAction.CASCADE)
    private ProductEntity product;

	public CartProductsEntity() {
		super();
	}

	public CartProductsEntity(CartProductId id, CartEntity cart, ProductEntity product) {
		super();
		this.id = id;
		this.cart = cart;
		this.product = product;
	}

	public CartProductId getId() {
		return id;
	}

	public void setId(CartProductId id) {
		this.id = id;
	}

	public CartEntity getCart() {
		return cart;
	}

	public void setCart(CartEntity cart) {
		this.cart = cart;
	}

	public ProductEntity getProduct() {
		return product;
	}

	public void setProduct(ProductEntity product) {
		this.product = product;
	}
	
}
